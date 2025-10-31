package org.otabek.dao.parser;

import org.otabek.entity.itemCategory.Teapot;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class TeapotCsvFileParser implements CsvFileParser<Teapot> {
    @Override
    public Collection<Teapot> parse(String text) {
        Collection<Teapot> collection = new ArrayList<>();
        try {
            FileReader reader = new FileReader(new File(text));
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] split = line.split(";");

                Teapot teapot = new Teapot();
                teapot.setId(Integer.parseInt(split[0].trim()));
                teapot.setName(split[1].trim());
                teapot.setWidth(Float.parseFloat(split[2].trim()));
                teapot.setColor(split[3].trim());
                teapot.setPrice(Float.parseFloat(split[4].trim()));
                teapot.setStyle(split[5].trim());
                collection.add(teapot);
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Teapot parser is not available");
        }
        return collection;
    }
}
