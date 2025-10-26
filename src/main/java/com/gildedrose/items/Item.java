package com.gildedrose.items;

public class Item {

    protected final String name;

    public int sellIn;

    protected int quality;

    public Item(String name, int sellIn, int quality) {
        this.name = name;
        this.sellIn = sellIn;
        this.addToQuality(quality);
    }

    public final String getName() {
        return this.name;
    }

    public final int getQuality() {
        return this.quality;
    }

    protected final void addToQuality(int value) {
        this.quality += value;
        if (this.quality > 50) {
            this.quality = 50;
        }
        if (this.quality < 0) {
            this.quality = 0;
        }
    }

    public void updateItem() {
        this.sellIn--;
        this.addToQuality(-1);
    }

    @Override
    public final String toString() {
        return this.name + ", " + this.sellIn + ", " + this.quality;
    }
}
