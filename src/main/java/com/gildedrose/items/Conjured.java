package com.gildedrose.items;

public class Conjured extends Item {
    
    public Conjured(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    @Override
    public void updateItem() {
        this.sellIn--;
        this.addToQuality(-2);
    }
}