package chap01.quick.examples;

import com.fasterxml.jackson.databind.ObjectMapper;
import utils.MyObject;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;

import static io.vavr.API.println;

public class WritingReadingFiles {

    public static void main(String[] args) throws IOException {
        readingWritingFile();
    }

    private static void readingWritingFile() throws IOException {
        MyObject myObject = new MyObject();
        myObject.setIntVal(3);
        myObject.setStringVal("test string");
        myObject.setList(Arrays.asList("item1", "item2"));

        //create temp file
        File tempFile = File.createTempFile("jackson-", ".txt");
        println("-- saving to file --");
        println(tempFile);

        //write myObject as JSON to file
        ObjectMapper om = new ObjectMapper();
        om.writeValue(tempFile, myObject);

        //reading
        println("-- reading as text from file --");
        String s = new String(Files.readAllBytes(tempFile.toPath()));
        println(s);

        println("-- reading as Object from file --");
        MyObject myObject2 = om.readValue(tempFile, MyObject.class);
        println(myObject2);
    }
}