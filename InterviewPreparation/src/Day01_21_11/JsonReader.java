package Day01_21_11;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;

public class JsonReader {

    public List<Employee> loadEmployees() throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        ClassLoader classLoader = getClass().getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream("employees.json");

        List<Employee> employees = mapper.readValue(
                inputStream,
                new TypeReference<List<Employee>>() {}
        );

        return employees;
    }
}
