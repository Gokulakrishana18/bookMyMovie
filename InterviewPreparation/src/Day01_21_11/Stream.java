package Day01_21_11;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.List;
public class Stream {

    public static void main(String[] args) {
        Practice practice = new Practice();

        ObjectMapper mapper = new ObjectMapper();

        ClassLoader classLoader = Main.class.getClassLoader();
        InputStream inputStream = classLoader.getResourceAsStream("employees.json");

        List<Employee> employees = mapper.readValue(
                inputStream,
                new TypeReference<List<Employee>>() {}
        );

        employees.forEach(System.out::println);
    }

    }
}
