package com.simplelearning.jse;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        System.out.println( "Hello World!" );
        
        List<String> numberNames = new ArrayList<>();
        numberNames.add("one");
        numberNames.add("two");
        numberNames.add("three");
        
        for (String name: numberNames) {
        	System.out.println(name);
        }
        
    }
}
