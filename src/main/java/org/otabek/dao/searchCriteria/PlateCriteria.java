package org.otabek.dao.searchCriteria;

import org.otabek.entity.itemCategory.Plate;

public class PlateCriteria extends AbstractCriteria<Plate> {
    @Override
    public Class<Plate> getTablewaresType() {
        return Plate.class;
    }
}