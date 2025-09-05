package chap01.quick.examples;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URL;

public class ReadingUrl {

    public static void main(String[] args) throws IOException {
        readingFromUrl();
    }

    private static void readingFromUrl() throws IOException {
        URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");

        Object o = new ObjectMapper().readValue(url, Object.class);

        System.out.println(o);
        System.out.println("Read as: "+o.getClass().getName());
    }
}