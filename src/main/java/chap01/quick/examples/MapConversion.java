package chap01.quick.examples;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

import static io.vavr.API.println;

/**
 * Simple Java Object Conversion
 */
public class MapConversion {

    public static final ObjectMapper om = new ObjectMapper();

    public static void main(String[] args) throws Exception {
        mapToJson();
        println();
        jsonToMap();
    }

    public static void mapToJson() throws Exception {
        Map<String, Integer> map = new HashMap<String, Integer>() {{
                                        put("one", 1);
                                        put("two", 2);
                                    }};

        println("mapToJson() : " + om.writeValueAsString(map));
    }

    public static void jsonToMap() throws Exception {
        String jsonString = "{\"bananas\":2,\"apple\":5}";
        Map<String, Integer> map = om.readValue(jsonString, Map.class);

        println("jsonToMap() : " + map);
        println(map.getClass());
    }
}