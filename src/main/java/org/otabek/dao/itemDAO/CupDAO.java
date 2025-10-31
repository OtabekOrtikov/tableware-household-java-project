package org.otabek.dao.itemDAO;

import org.otabek.dao.AbstractDAO;
import org.otabek.dao.parser.CupCsvFileParser;
import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.itemCategory.Cup;

import java.util.Collection;

public class CupDAO extends AbstractDAO<Cup> {
    public CupDAO() {
        super("src/main/resources/cups.csv", new CupCsvFileParser());
    }

    @Override
    public Collection<Cup> find(SearchCriteria<Cup> criteria) {
        return super.find(criteria);
    }
}
