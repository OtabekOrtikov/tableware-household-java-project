package org.otabek.dao.parser;

import java.util.Collection;

public interface CsvFileParser<A> {
    Collection<A> parse(String line) ;

}
