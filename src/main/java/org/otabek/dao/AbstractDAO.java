package org.otabek.dao;

import org.otabek.dao.parser.CsvFileParser;
import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.Tablewares;

import java.util.Collection;

public abstract class AbstractDAO<A extends Tablewares> implements TablewaresDAO<A> {
    private final String filePath;
    private final CsvFileParser<A> parser;

    protected AbstractDAO(String path, CsvFileParser<A> parser) {
        this.filePath = path;
        this.parser = parser;
    }

    @Override
    public Collection<A> find(SearchCriteria<A> criteria) {
        return parser.parse(filePath)
                .stream()
                .filter(criteria::test)
                .toList();
    }
}
