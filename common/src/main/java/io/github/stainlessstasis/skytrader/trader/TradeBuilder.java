package io.github.stainlessstasis.skytrader.trader;

import io.github.stainlessstasis.skytrader.ModConstants;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.TradeSet;
import net.minecraft.world.item.trading.VillagerTrade;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;

import java.util.*;

public class TradeBuilder {
    public static final Map<ResourceKey<TradeSet>, List<ResourceKey<VillagerTrade>>> CATEGORIZED_TRADES = new LinkedHashMap<>();

    private final String id;
    private final ResourceKey<VillagerTrade> key;
    private final Item sellItem;
    private ItemStackTemplate overrideTemplate = null;
    private int sellCount = 1;
    // emerald price range (min == max means a fixed price)
    private int minPrice = 1;
    private int maxPrice = 1;
    private int maxUses = 12;
    private int xp = -1; // calculate based on the emerald cost if not defined later on
    private float reputationDiscount = 0.05f;
    private final List<LootItemFunction.Builder> functions = new ArrayList<>();

    public TradeBuilder(String id, Item sellItem) {
        this.id = id;
        this.key = ResourceKey.create(Registries.VILLAGER_TRADE, ModConstants.id(id));
        this.sellItem = sellItem;
    }

    public static TradeBuilder sell(String id, Item item) {
        return new TradeBuilder(id, item);
    }

    public static TradeBuilder sellStackTemplate(String id, ItemStackTemplate template) {
        TradeBuilder builder = new TradeBuilder(id, template.item().value());
        builder.overrideTemplate = template;
        return builder;
    }

    public static ContextIntProvider intExactly(int value) {
        return new ConstantValue(value);
    }

    public static ContextIntProvider intBetween(int min, int max) {
        return new UniformGenerator(
                Holder.direct(new ConstantValue(min)),
                Holder.direct(new ConstantValue(max)));
    }

    public TradeBuilder count(int count) {
        this.sellCount = count;
        return this;
    }

    public TradeBuilder price(int min, int max) {
        this.minPrice = min;
        this.maxPrice = max;
        return this;
    }

    public TradeBuilder price(int flatPrice) {
        this.minPrice = flatPrice;
        this.maxPrice = flatPrice;
        return this;
    }

    public TradeBuilder maxUses(int maxUses) {
        this.maxUses = maxUses;
        return this;
    }

    public TradeBuilder xp(int xp) {
        this.xp = xp;
        return this;
    }

    public TradeBuilder withFunction(LootItemFunction.Builder function) {
        this.functions.add(function);
        return this;
    }

    public ResourceKey<VillagerTrade> build(ResourceKey<TradeSet> tradeSet, BootstrapContext<VillagerTrade> context) {
        int xp = this.xp;
        if (xp == -1) {
            float cost = this.minPrice;
            xp = cost > 8 ? 15 : cost > 4 ? 7 : 3;
        }

        ItemStackTemplate template = overrideTemplate != null
                ? overrideTemplate
                : new ItemStackTemplate(this.sellItem, this.sellCount);

        TradeCost cost;
        if (this.minPrice == this.maxPrice) {
            cost = new TradeCost(Items.EMERALD, this.minPrice);
        } else {
            Holder<ContextIntProvider> range = Holder.direct(intBetween(this.minPrice, this.maxPrice));
            cost = new TradeCost(Items.EMERALD, range);
        }

        VillagerTrade.Builder builder = VillagerTrade.builder(cost, template, this.maxUses, xp, this.reputationDiscount);

        for (LootItemFunction.Builder function : this.functions) {
            builder.addModifier(function);
        }

        context.register(this.key, builder.build());

        CATEGORIZED_TRADES.computeIfAbsent(tradeSet, _ -> new ArrayList<>()).add(this.key);
        return this.key;
    }
}