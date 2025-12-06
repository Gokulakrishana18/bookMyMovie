package com.LambdaHandler.connectWithS3.Handler;

import com.amazonaws.services.lambda.runtime.events.S3Event;
import com.amazonaws.services.lambda.runtime.events.models.s3.S3EventNotification;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.ObjectMetadata;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.*;
import java.util.*;

public class S3LambdaHandler implements RequestHandler<S3Event, String> {

    private final AmazonS3 s3Client = AmazonS3ClientBuilder.defaultClient();

    @Override
    public String handleRequest(S3Event s3event, Context context) {
        try {
            S3EventNotification.S3EventNotificationRecord record = s3event.getRecords().get(0);
            String bucket = record.getS3().getBucket().getName();
            String key = record.getS3().getObject().getKey();

            // Read original CSV
            S3Object s3Object = s3Client.getObject(bucket, key);
            BufferedReader reader = new BufferedReader(new InputStreamReader(s3Object.getObjectContent()));

            CSVParser parser = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            List<CSVRecord> records = parser.getRecords();
            List<String> headers = new ArrayList<>(parser.getHeaderNames());

            // Add a new header
            String newHeader = "status";
            if (!headers.contains(newHeader)) {
                headers.add(newHeader);
            }

            // Prepare modified CSV in memory
            StringWriter stringWriter = new StringWriter();
            CSVPrinter csvPrinter = new CSVPrinter(stringWriter, CSVFormat.DEFAULT.withHeader(headers.toArray(new String[0])));

            for (CSVRecord row : records) {
                List<String> rowData = new ArrayList<>();
                for (String header : parser.getHeaderNames()) {
                    rowData.add(row.get(header));
                }
                rowData.add("processed"); // new field value
                csvPrinter.printRecord(rowData);
            }

            csvPrinter.flush();

            // Upload modified CSV back to S3 (you can choose same or new key)
            String newKey = key.replace(".csv", "_processed.csv");
            byte[] csvBytes = stringWriter.toString().getBytes();
            ByteArrayInputStream inputStream = new ByteArrayInputStream(csvBytes);

            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentType("text/csv");
            metadata.setContentLength(csvBytes.length);

            s3Client.putObject(bucket, newKey, inputStream, metadata);

            return "CSV processed and uploaded to: " + newKey;

        } catch (Exception e) {
            context.getLogger().log("Error: " + e.getMessage());
            return "Error: " + e.getMessage();
        }
    }
}

