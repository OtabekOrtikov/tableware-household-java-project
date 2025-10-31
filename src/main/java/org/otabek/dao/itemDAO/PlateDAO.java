package org.otabek.dao.itemDAO;

import org.otabek.dao.AbstractDAO;
import org.otabek.dao.parser.PlateCsvFileParser;
import org.otabek.dao.searchCriteria.SearchCriteria;
import org.otabek.entity.itemCategory.Cup;
import org.otabek.entity.itemCategory.Plate;

import java.util.Collection;

public class PlateDAO extends AbstractDAO<Plate> {
    public PlateDAO() {
        super("src/main/resources/plate.csv", new PlateCsvFileParser());
    }
    @Override
    public Collection<Plate> find(SearchCriteria<Plate> criteria) {
        return super.find(criteria);
    }
}
