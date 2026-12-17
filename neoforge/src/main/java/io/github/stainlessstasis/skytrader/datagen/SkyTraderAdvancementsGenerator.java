package io.github.stainlessstasis.skytrader.datagen;

import io.github.stainlessstasis.skytrader.ModConstants;
import io.github.stainlessstasis.skytrader.ModAdvancements;
import io.github.stainlessstasis.skytrader.item.ModItems;
import net.minecraft.advancements.*;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.ImpossibleTrigger;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class SkyTraderAdvancementsGenerator extends AdvancementSubProvider {
    public SkyTraderAdvancementsGenerator(BootstrapContext<Advancement> output) {
        super(output);
    }

    @Override
    public void generate() {
        DataComponentPatch glint = DataComponentPatch.builder()
                .set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                .build();

        // ROOT
        add(ModAdvancements.ROOT, null,
                new ItemStackTemplate(ModItems.SKYFARE_TICKET.get()), "root",
                Identifier.withDefaultNamespace("block/light_blue_concrete_powder"),
                AdvancementType.TASK, false, false, true, 0, "interact_with_sky_trader"
        );

        // WELCOME ABOARD
        add(ModAdvancements.WELCOME_ABOARD, ModAdvancements.ROOT,
                new ItemStackTemplate(ModItems.SKYFARE_TICKET.get()), "welcome_aboard", null,
                AdvancementType.TASK, true, true, false, 15, "board_sky_trader_ghast"
        );

        // FREE BIRD
        add(ModAdvancements.FREE_BIRD, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.FEATHER), "free_bird", null,
                AdvancementType.GOAL, true, true, false, 50, "jump_off_sky_trader_ghast"
        );

        // NO FLY LIST
        add(ModAdvancements.NO_FLY_LIST, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.BARRIER), "no_fly_list", null,
                AdvancementType.CHALLENGE, true, true, true, 100, "kicked_off_sky_trader_ghast"
        );

        // THAT'S NOT A SEAT
        add(ModAdvancements.NOT_A_SEAT, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.SADDLE), "not_a_seat", null,
                AdvancementType.GOAL, true, true, false, 15, "block_takeoff"
        );

        // STAR TRAVELER
        add(ModAdvancements.STAR_TRAVELER, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.NETHER_STAR), "star_traveler", null,
                AdvancementType.CHALLENGE, true, true, false, 100, "board_flight_really_high"
        );

        // SNACK RUN
        add(ModAdvancements.SNACK_RUN, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.COOKIE), "snack_run", null,
                AdvancementType.GOAL, true, true, false, 25, "buy_sky_trader_snack"
        );

        // FIRST CLASS CUSTOMER
        add(ModAdvancements.FIRST_CLASS_CUSTOMER, ModAdvancements.SNACK_RUN,
                new ItemStackTemplate(Items.COOKIE, 1, glint), "first_class_customer", null,
                AdvancementType.GOAL, true, true, false, 50, "buy_all_sky_trader_snack"
        );

        // YOU CALLED
        add(ModAdvancements.YOU_CALLED, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(ModItems.SKYFLARE.get()), "you_called", null,
                AdvancementType.TASK, true, true, false, 15, "use_skyflare"
        );

        // A BIT REDUNDANT, DON'T YOU THINK
        add(ModAdvancements.A_BIT_REDUNDANT, ModAdvancements.YOU_CALLED,
                new ItemStackTemplate(Items.ELYTRA), "a_bit_redundant", null,
                AdvancementType.GOAL, true, true, false, 25, "use_skyflare_with_elytra"
        );

        // THERE'S NO SKY HERE
        add(ModAdvancements.THERES_NO_SKY_HERE, ModAdvancements.YOU_CALLED,
                new ItemStackTemplate(ModItems.SKYFLARE.get(), 1, glint), "theres_no_sky_here", null,
                AdvancementType.GOAL, true, true, true, 25, "use_skyflare_not_in_overworld"
        );

        // NO FLIGHT DELAYS HERE
        add(ModAdvancements.NO_FLIGHT_DELAYS, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.LIGHTNING_ROD.waxed().unaffected()), "no_flight_delays", null,
                AdvancementType.GOAL, true, true, false, 25, "fly_through_thunderstorm"
        );

        // PERMISSION DENIED
        add(ModAdvancements.PERMISSION_DENIED, ModAdvancements.NO_FLIGHT_DELAYS,
                new ItemStackTemplate(Items.LIGHTNING_ROD.waxed().oxidized()), "permission_denied", null,
                AdvancementType.GOAL, true, true, true, 25, "struck_by_lightning_during_flight"
        );

        // LOCAL COMMUTER
        add(ModAdvancements.LOCAL_COMMUTER, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.HAY_BLOCK), "local_commuter", null,
                AdvancementType.GOAL, true, true, false, 25, "board_flight_while_in_village"
        );

        // A TERRIBLE DAY FOR RAIN
        // yes the negative xp is intentional. why would you do that?
        add(ModAdvancements.TERRIBLE_DAY_FOR_RAIN, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.GHAST_TEAR), "terrible_day_for_rain", null,
                AdvancementType.GOAL, true, true, true, -25, "turn_trader_ghast_hostile"
        );

        // NO REFUNDS
        add(ModAdvancements.NO_REFUNDS, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.EMERALD), "no_refunds", null,
                AdvancementType.CHALLENGE, true, true, false, 100, "scammed_by_sky_trader"
        );

        // TRANSATLANTIC TRAVEL
        add(ModAdvancements.TRANSATLANTIC_TRAVEL, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.WATER_BUCKET), "transatlantic_travel", null,
                AdvancementType.GOAL, true, true, false, 25, "fly_over_a_lot_of_ocean"
        );

        // CHANGING CLIMATES
        add(ModAdvancements.CHANGING_CLIMATES, ModAdvancements.TRANSATLANTIC_TRAVEL,
                new ItemStackTemplate(Items.FILLED_MAP), "changing_climates", null,
                AdvancementType.CHALLENGE, true, true, false, 100, "fly_over_a_lot_of_biomes"
        );

        // FLIGHT PLAN
        add(ModAdvancements.FLIGHT_PLAN, ModAdvancements.WELCOME_ABOARD,
                new ItemStackTemplate(Items.WRITABLE_BOOK), "flight_plan", null,
                AdvancementType.TASK, true, true, false, 15, "plan_a_flight"
        );
    }

    private void add(
            Identifier id, @Nullable Identifier parent, ItemStackTemplate icon, String name,
            @Nullable Identifier background, AdvancementType type,
            boolean showToast, boolean announceChat, boolean hidden,
            int xp, String criterion
    ) {
        Advancement.Builder builder = Advancement.Builder.advancement();
        Component title = Component.translatable("advancements." + ModConstants.MOD_ID + "." + name + ".title");
        Component description = Component.translatable("advancements." + ModConstants.MOD_ID + "." + name + ".description");

        if (parent == null) {
            if (background == null) throw new IllegalArgumentException("Root advancement " + id + " needs a background");
            builder.rootDisplay(icon, title, description, background, type, showToast, announceChat, hidden);
        } else {
            // TODO: do something about deprecation
            builder.parent(parent);
            builder.display(icon, title, description, type, showToast, announceChat, hidden);
        }

        builder.rewards(AdvancementRewards.Builder.experience(xp))
                .addCriterion(criterion, CriteriaTriggers.IMPOSSIBLE.createCriterion(new ImpossibleTrigger.TriggerInstance()))
                .requirements(AdvancementRequirements.allOf(List.of(criterion)))
                .save(this.output, id.toString());
    }
}