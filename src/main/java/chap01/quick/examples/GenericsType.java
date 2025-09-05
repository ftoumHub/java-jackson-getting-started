package chap01.quick.examples;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import utils.MyObject;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;


public class GenericsType {

    private static final ObjectMapper om = new ObjectMapper();

    public static void main(String[] args) throws IOException {
        MyObject myObject = new MyObject();
        myObject.setIntVal(3);
        myObject.setStringVal("test String");
        myObject.setList(Arrays.asList("one", "two"));
        Map<String, MyObject> map = new HashMap<String, MyObject>() {{
            put("myKey", myObject);
        }};

        String jsonString = om.writeValueAsString(map);
        System.out.println(jsonString);

        Map<String, MyObject> map2 = om.readValue(jsonString, Map.class);
        System.out.println(map2.get("myKey"));

        Map<String, MyObject> map3 = om.readValue(jsonString, new TypeReference<Map<String, MyObject>>(){});
        System.out.println(map3.get("myKey"));
    }
}