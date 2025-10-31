package org.otabek.entity;

import java.util.Objects;

@SuppressWarnings("unchecked")
public abstract class Tablewares/*<void extends Tablewares<void>> */{
    private int id;
    private String name;
    private float width;
    private String color;
    private float price;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getWidth() {
        return width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return commonFields();
    }

    protected String commonFields() {
        return "| " + id + " | " + name + " | " + width + "sm | " + color + " | " + price + "$ | ";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tablewares that = (Tablewares) o;
        return id == that.id && Float.compare(width, that.width) == 0 && Float.compare(price, that.price) == 0 && Objects.equals(name, that.name) && Objects.equals(color, that.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, width, color, price);
    }
}