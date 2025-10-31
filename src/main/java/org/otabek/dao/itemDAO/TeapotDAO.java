package org.otabek.dao.itemDAO;

import org.otabek.dao.AbstractDAO;
import org.otabek.dao.parser.TeapotCsvFileParser;
import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.itemCategory.Teapot;

import java.util.Collection;

public class TeapotDAO extends AbstractDAO<Teapot> {
    public TeapotDAO() {
        super("src/main/resources/teapots.csv", new TeapotCsvFileParser());
    }

    @Override
    public Collection<Teapot> find(SearchCriteria<Teapot> criteria) {
        return super.find(criteria);
    }
}
