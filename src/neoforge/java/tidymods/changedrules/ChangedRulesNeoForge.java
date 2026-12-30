package tidymods.changedrules;

import net.minecraft.commands.Commands;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@Mod(ChangedRules.MOD_ID)
public final class ChangedRulesNeoForge {
    public ChangedRulesNeoForge() {
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent event) -> ChangedRules.register(event.getDispatcher(), event.getCommandSelection() != Commands.CommandSelection.INTEGRATED));
    }
}
