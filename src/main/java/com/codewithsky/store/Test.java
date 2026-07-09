package com.codewithsky.store;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.StringReader;

@Service
public class Test {

    public Test() {
        StringBuilder buffer = new StringBuilder("Hello");
        buffer.append(" World!");
        System.out.println("Test "+ buffer);

        StringReader reader = new StringReader(buffer.toString());
        try {
            int data = reader.read();
            while (data != -1) {
                System.out.println((char) data);
                reader.skip('l');
                reader.mark(2);
                data = reader.read();
            }
            System.out.println(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
