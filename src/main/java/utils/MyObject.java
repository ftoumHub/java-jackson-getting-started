package utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyObject {

    private int intVal;
    private String StringVal;
    private List<String> list;

    @Override
    public String toString() {
        return "MyObject{" +
                "intVal=" + intVal +
                ", StringVal='" + StringVal + '\'' +
                ", list=" + list +
                '}';
    }
}