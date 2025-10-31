package org.otabek.entity.itemCategory;

import org.otabek.entity.Tablewares;

public class Teapot extends Tablewares {
    private String style;

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    @Override
    public String toString() {
        return commonFields() + style + " |";
    }
}