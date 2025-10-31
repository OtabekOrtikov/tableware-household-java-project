package org.otabek.dao.parser;

import org.otabek.entity.itemCategory.Cup;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;

public class CupCsvFileParser implements CsvFileParser<Cup> {
    @Override
    public Collection<Cup> parse(String text) {
        Collection<Cup> collection = new ArrayList<>();
        try {
            FileReader reader = new FileReader(new File(text));
            BufferedReader bufferedReader = new BufferedReader(reader);
            bufferedReader.readLine();
            String line = bufferedReader.readLine();
            while (line != null) {
                String[] split = line.split(";");

                Cup cup = new Cup();
                cup.setId(Integer.parseInt(split[0].trim()));
                cup.setName(split[1].trim());
                cup.setWidth(Float.parseFloat(split[2].trim()));
                cup.setColor(split[3].trim());
                cup.setPrice(Float.parseFloat(split[4].trim()));
                cup.setCategory(split[5].trim());
                collection.add(cup);
                line = bufferedReader.readLine();
            }
        } catch (IOException e) {
            System.out.println("Cup parser is not available");
        }
        return collection;
    }
}
