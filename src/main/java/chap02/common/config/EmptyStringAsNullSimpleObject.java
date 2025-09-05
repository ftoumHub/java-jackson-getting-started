package chap02.common.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

public class EmptyStringAsNullSimpleObject {

    public static void main(String[] args) throws IOException {
        defaultOutput();
    }

    private static void defaultOutput() throws IOException {
        String s = "{\"myObjKey\":\"\"}";
        System.out.println("input:\n " + s);
        ObjectMapper om = new ObjectMapper();
        Map<String, BigDecimal> myObject = om.readValue(s, new TypeReference<Map<String, BigDecimal>>() { });
        System.out.println(myObject);
    }
}