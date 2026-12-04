package me.ayydxn.journeytothefarlands.mixin.client.gui.screens;

import com.google.common.collect.Lists;
import me.ayydxn.journeytothefarlands.client.gui.tabs.FarlandsWorldSettingsTab;
import me.ayydxn.journeytothefarlands.options.PendingWorldSettings;
import net.minecraft.client.gui.components.tabs.Tab;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(CreateWorldScreen.class)
public class CreateWorldScreenMixin
{
    @Inject(method = "<init>", at = @At("TAIL"))
    private void resetPendingWorldSettings(CallbackInfo ci)
    {
        PendingWorldSettings.reset();
    }

    @ModifyArg(method = "init", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/tabs/TabNavigationBar$Builder;addTabs([Lnet/minecraft/client/gui/components/tabs/Tab;)Lnet/minecraft/client/gui/components/tabs/TabNavigationBar$Builder;"), index = 0)
    public Tab[] addFarlandsWorldSettingsTab(Tab[] tabs)
    {
        List<Tab> currentTabs = Lists.newArrayList(tabs);
        currentTabs.add(2, new FarlandsWorldSettingsTab()); // Places it before the More tab

        return currentTabs.toArray(new Tab[0]);
    }
}
