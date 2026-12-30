package tidymods.changedrules;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;

public final class ChangedRulesFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, access, environment) -> ChangedRules.register(dispatcher, environment != Commands.CommandSelection.INTEGRATED));
    }
}
