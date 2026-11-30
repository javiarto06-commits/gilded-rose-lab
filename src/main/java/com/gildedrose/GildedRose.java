package com.gildedrose;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (items[i].name.equals("Aged Brie")) {
                if (items[i].quality >= 0 && items[i].quality <= 50) {
                    if (items[i].sellIn <= 0) {
                        items[i].quality = items[i].quality + 2;
                    } else {
                        items[i].quality++;
                    }
                    if (items[i].quality > 50){
                        items[i].quality = 50;
                    }
                }
            } else if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (items[i].quality >= 0 && items[i].quality <= 50) {
                    if (items[i].sellIn > 10) {
                        items[i].quality++;
                    }
                    if (items[i].sellIn <= 10 && items[i].sellIn > 5) {
                        items[i].quality = items[i].quality + 2;
                    }
                    if (items[i].sellIn <= 5 && items[i].sellIn > 0) {
                        items[i].quality = items[i].quality + 3;
                    }
                    if (items[i].sellIn <= 0) {
                        items[i].quality = 0;
                    }
                    if (items[i].quality > 50){
                        items[i].quality = 50;
                    }
                }
            } else if (items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                continue;
            } else {
                if (items[i].quality >= 0 && items[i].quality <= 50) {
                    if (items[i].sellIn <= 0) {
                        items[i].quality = items[i].quality - 2;
                    } else {
                        items[i].quality--;
                    }
                    if (items[i].quality < 0) {
                            items[i].quality = 0;
                        }
                }
            }
            items[i].sellIn--;
        }
    }
}
