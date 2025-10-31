package org.otabek.dao.searchCriteria;

import org.otabek.entity.itemCategory.Teapot;

public class TeapotCriteria extends AbstractCriteria<Teapot> {
    @Override
    public Class<Teapot> getTablewaresType() {
        return Teapot.class;
    }
}