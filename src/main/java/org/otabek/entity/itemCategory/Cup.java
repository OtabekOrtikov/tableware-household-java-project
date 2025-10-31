package org.otabek.entity.itemCategory;

import org.otabek.entity.Tablewares;

public class Cup extends Tablewares {
    private String category;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return commonFields() + category + " |";
    }
}