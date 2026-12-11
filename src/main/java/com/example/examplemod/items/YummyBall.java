package com.example.examplemod.items;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class YummyBall extends Item {
    public static final FoodProperties RUBY_FOOD = new FoodProperties.Builder()
            .nutrition(6) // восстанавливает 6 единиц голода (3 сытости)
            .saturationMod(0.6f) // множитель насыщения
            .effect(() -> new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 0), 1.0f) // 10 сек скорости с шансом 100%
            // .fast() // быстрое поедание (как у сушёной ламинарии)
            // .alwaysEat() // можно есть при полной шкале голода (как золотое яблоко)
            // .meat() // помечает как мясо (для волков)
            .build();

    public YummyBall() {
        super(new Item.Properties().food(RUBY_FOOD));
    }
}
