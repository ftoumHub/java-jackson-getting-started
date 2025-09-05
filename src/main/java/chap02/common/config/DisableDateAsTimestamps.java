package chap02.common.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class DisableDateAsTimestamps {

    public static void main(String[] args) throws IOException {
        defaultOutput();
        disableDateAsTimestamps();
    }

    private static void defaultOutput() throws IOException {
        Date date = new Date();
        ObjectMapper om = new ObjectMapper();
        String s = om.writeValueAsString(new HashMap<String, Date>(){{
            put("myDate", date);
        }});
        System.out.println(s);
    }

    private static void disableDateAsTimestamps() throws IOException {
        Date date = new Date();
        ObjectMapper om = new ObjectMapper().disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        String s = om.writeValueAsString(new HashMap<String, Date>(){{
            put("myDate", date);
        }});
        System.out.println(s);
    }
}