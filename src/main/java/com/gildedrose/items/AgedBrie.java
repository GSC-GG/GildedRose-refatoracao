package com.gildedrose.items;

public class AgedBrie extends Item {
    
    public AgedBrie(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void updateItem() {
        this.sellIn--;
        this.addToQuality(+1);
    }
    
}