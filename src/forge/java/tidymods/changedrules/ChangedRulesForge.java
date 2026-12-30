package tidymods.changedrules;

import net.minecraft.commands.Commands;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(ChangedRules.MOD_ID)
public final class ChangedRulesForge {
    public ChangedRulesForge() {
        MinecraftForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> ChangedRules.register(event.getDispatcher(), event.getCommandSelection() != Commands.CommandSelection.INTEGRATED));
    }
}
