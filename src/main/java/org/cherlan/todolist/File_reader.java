package org.cherlan.todolist;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class MyFileProcessor {
    String filename;
    String directory = "src/main/resources/";

    MyFileProcessor(String filename) {
        this.filename = filename;
    }

    void read_file() {
        File myObj = new File(directory + filename);
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String data = myReader.nextLine();
                System.out.println(data);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error reading File");
            e.printStackTrace();
        }
    }

    void write_file() {
        try ( FileWriter myWriter = new FileWriter(this.directory + this.filename, true);
            Scanner myInputScanner = new Scanner(System.in)) {
            String c = myInputScanner.nextLine();
            myWriter.append(c).append(System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Could not read your answer");
            String c = "n";
        }
    }
}   