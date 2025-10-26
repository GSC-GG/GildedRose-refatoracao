package com.gildedrose.items;

public class BackstagePasses extends Item {

    public BackstagePasses(String name, int sellIn, int quality) {
        super(name, sellIn, quality);
    }

    @Override
    public void updateItem() {
        if (this.sellIn < 0) {
            this.addToQuality(-50);
        }
        else if (this.sellIn <= 5) {
            this.addToQuality(+3);
        }
        else if (this.sellIn <= 10) {
            this.addToQuality(+2);
        }
        else this.sellIn--;
    }
}
