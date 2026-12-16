package com.mrcrayfish.furniture.refurbished.data;

import com.mrcrayfish.furniture.refurbished.Constants;
import com.mrcrayfish.furniture.refurbished.core.ModDamageTypes;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

import java.util.concurrent.CompletableFuture;

/**
 * Author: MrCrayfish
 */
public class FurnitureRegistryProvider extends FabricDynamicRegistryProvider
{
    public FurnitureRegistryProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture)
    {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries)
    {
        entries.add(ModDamageTypes.CEILING_FAN, new DamageType("refurbished_furniture.ceiling_fan", 0.1F));

        this.addOwned(registries, entries, Registries.RECIPE);
        this.addOwned(registries, entries, Registries.ADVANCEMENT);
        this.addOwned(registries, entries, Registries.LOOT_TABLE);
    }

    // Only copy this mod's entries, otherwise vanilla's recipes and loot tables get written out too
    private <T> void addOwned(HolderLookup.Provider registries, Entries entries, ResourceKey<? extends Registry<T>> registryKey)
    {
        registries.lookupOrThrow(registryKey).listElements()
            .filter(holder -> holder.key().identifier().getNamespace().equals(Constants.MOD_ID))
            .forEach(holder -> entries.add(holder.key(), holder.value()));
    }

    @Override
    public String getName()
    {
        return "Refurbished Furniture Registry Provider";
    }
}