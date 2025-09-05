package utils;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@JsonPropertyOrder({"name", "phoneNumber","email", "salary", "id" })
public class Employee {

    private final String id;
    private final String name;
    private final int salary;
    private final String phoneNumber;
    private final String email;
}