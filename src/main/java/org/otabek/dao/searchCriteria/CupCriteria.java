package org.otabek.dao.searchCriteria;

import org.otabek.entity.itemCategory.Cup;

public class CupCriteria extends AbstractCriteria<Cup> {
    @Override
    public Class<Cup> getTablewaresType() {
        return Cup.class;
    }
}