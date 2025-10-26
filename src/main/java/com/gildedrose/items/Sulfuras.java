package com.gildedrose.items;

public class Sulfuras extends Item {
    
    public Sulfuras(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }
    
    public Sulfuras(String name, int quality) {
        super(name, 0, quality);
    }

    @Override
    public void updateItem() {}    
}