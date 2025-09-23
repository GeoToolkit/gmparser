package com.geotoolkit.gmparser.model;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class GravityModel {
  List<ModelLine> lines = new ArrayList<>();
  List<ModelLine> readModel(String fileName) throws IOException {
    final Path path = Paths.get(fileName);
    String line;
    try(BufferedReader reader = Files.newBufferedReader(path)) {
      System.out.println("Skipping description");
     line = reader.readLine();
     while (!line.startsWith("end_of_head")) {
       line = reader.readLine();
     }
      ModelLine modelLine = new ModelLine((short) 0, (short) 0,0,0,0,0);
      System.out.println("Starting parsing model");
     while(reader.ready()) {

       line = reader.readLine();
       String[] elements = line.split(" +");
       modelLine = new ModelLine(Short.parseShort(elements[1]),
           Short.parseShort(elements[2]), Double.parseDouble(elements[3]),
           Double.parseDouble(elements[4]), Double.parseDouble(elements[5]),
           Double.parseDouble(elements[6]));
       lines.add(modelLine);
     }
      System.out.println("Degree = " + modelLine.degree + " , Order = " + modelLine.order());
    System.out.println(lines.size());

    }
    return lines;
  }
  record ModelLine(short degree, short order, double cnm, double snm, double dcnm, double dsnm) {}
}


