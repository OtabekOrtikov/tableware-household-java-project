package org.otabek.dao.parser;

import org.otabek.entity.itemCategory.Plate;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class PlateCsvFileParser implements CsvFileParser<Plate> {
    @Override
    public Collection<Plate> parse(String path) {
        Collection<Plate> collection = new ArrayList<>();
        try {
            FileReader reader = new FileReader(new File(path));
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();
            String text = bufferedReader.readLine();
            while (text != null) {
                String[] split = text.split(";");

                Plate plate = new Plate();
                plate.setId(Integer.parseInt(split[0].trim()));
                plate.setName(split[1].trim());
                plate.setWidth(Float.parseFloat(split[2].trim()));
                plate.setColor(split[3].trim());
                plate.setPrice(Float.parseFloat(split[4].trim()));
                plate.setRadius(Float.parseFloat(split[5].trim()));
                collection.add(plate);
                text = bufferedReader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Plate parser is not available");
        }
        return collection;
    }
}
