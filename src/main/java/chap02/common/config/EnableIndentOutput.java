package chap02.common.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import utils.MyObject;

import java.io.IOException;
import java.util.Arrays;


public class EnableIndentOutput {

    public static void main(String[] args) throws IOException {
        defaultOutput();
        enableIndentOutput();
    }

    private static void defaultOutput() throws JsonProcessingException {
        MyObject myObject = new MyObject(3, "test String", Arrays.asList("one", "two"));

        ObjectMapper om = new ObjectMapper();
        String s = om.writeValueAsString(myObject);
        System.out.println(s);
    }

    private static void enableIndentOutput() throws JsonProcessingException {
        MyObject myObject = new MyObject(3, "test String", Arrays.asList("one", "two"));

        ObjectMapper om = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        String s = om.writeValueAsString(myObject);
        System.out.println(s);
    }
}