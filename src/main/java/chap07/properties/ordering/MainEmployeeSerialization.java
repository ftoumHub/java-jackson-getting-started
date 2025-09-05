package chap07.properties.ordering;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import utils.Employee;

import java.io.IOException;

public class MainEmployeeSerialization {

    private static final ObjectMapper om = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    public static void main(String[] args) throws IOException {
        Employee e = new Employee("1", "Jack", 3000, "111-111-111", "jack@example.com");

        System.out.println("-- before serialization --");
        System.out.println(e);

        String jsonString = om.writeValueAsString(e);
        System.out.println("-- after serialization --");
        System.out.println(jsonString);
    }
}
