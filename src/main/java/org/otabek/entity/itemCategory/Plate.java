package org.otabek.entity.itemCategory;

import org.otabek.entity.Tablewares;

public class Plate extends Tablewares {
    private float radius;

    public float getRadius() {
        return radius;
    }

    public void setRadius(float radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return commonFields() + radius + " |";
    }
}