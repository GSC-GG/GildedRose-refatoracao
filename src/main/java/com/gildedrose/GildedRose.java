package com.gildedrose;

import com.gildedrose.items.AgedBrie;
import com.gildedrose.items.BackstagePasses;
import com.gildedrose.items.Conjured;
import com.gildedrose.items.Item;
import com.gildedrose.items.Sulfuras;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        items = this.setItensClasses(items);
        this.items = items;
    }

    private Item[] setItensClasses(Item[] items) {
        Item[] modifiedItems = new Item[items.length];
        for (int i = 0; i < modifiedItems.length; i++) {
            if (items[i].getName().contains("Aged Brie")) {
                modifiedItems[i] = new AgedBrie(items[i].getName(), items[i].sellIn, items[i].getQuality());
            }
            else if (items[i].getName().contains("Backstage passes")) {
                modifiedItems[i] = new BackstagePasses(items[i].getName(), items[i].sellIn, items[i].getQuality());
            }
            else if (items[i].getName().contains("Conjured")) {
                modifiedItems[i] = new Conjured(items[i].getName(), items[i].sellIn, items[i].getQuality());
            }
            else if (items[i].getName().contains("Sulfuras")) {
                modifiedItems[i] = new Sulfuras(items[i].getName(), items[i].sellIn, items[i].getQuality());
            }
            else {
                modifiedItems[i] = new Item(items[i].getName(), items[i].sellIn, items[i].getQuality());
            }
        }
        return modifiedItems;
    }

    public void updateQuality() {
        for (int i = 0; i < this.items.length; i++) {
            items[i].updateItem();
        }
    }    
}
