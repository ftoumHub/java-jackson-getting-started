package chap01.quick.examples;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import utils.MyObject;

import java.io.IOException;
import java.util.Arrays;

import static io.vavr.API.println;

public class PojoConversion {

    public static void main(String[] args) throws IOException {
        pojoToJson();
        println();
        jsonToPojo();
    }

    private static void pojoToJson() throws JsonProcessingException {
        MyObject pojo = new MyObject();
        pojo.setIntVal(3);
        pojo.setStringVal("test string");
        pojo.setList(Arrays.asList("item1", "item2"));

        println(new ObjectMapper().writeValueAsString(pojo));
    }

    private static void jsonToPojo() throws IOException {
        String jsonString = "{\"list\":[\"item3\",\"item4\"],\"stringVal\":\"test string2\",\"intVal\":5}";

        println(new ObjectMapper().readValue(jsonString, MyObject.class));
    }
}