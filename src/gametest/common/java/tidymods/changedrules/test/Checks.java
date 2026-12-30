package tidymods.changedrules.test;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.GameRules;
import tidymods.changedrules.ChangedRules;

/** Changes one yes/no rule and one number, looks for both in the list, then puts the old values back. */
public final class Checks {
    private Checks() {
    }

    public static void run(ServerLevel level, BlockPos origin) {
        MinecraftServer server = level.getServer();
        GameRules rules = level.getGameRules();
        //#if >=1.21.11
        //$ var drops = GameRules.BLOCK_DROPS;
        //$ var speed = GameRules.RANDOM_TICK_SPEED;
        //$ boolean oldDrops = rules.get(drops);
        //$ int oldSpeed = rules.get(speed);
        //$ rules.set(drops, true, server);
        //$ rules.set(speed, 3, server);
        //$ List<ChangedRules.Change> before = ChangedRules.list(rules);
        //$ rules.set(drops, false, server);
        //$ rules.set(speed, 7, server);
        //$ List<ChangedRules.Change> after = ChangedRules.list(rules);
        //$ String dropsId = drops.id();
        //$ String speedId = speed.id();
        //#else
        var drops = GameRules.RULE_DOBLOCKDROPS;
        var speed = GameRules.RULE_RANDOMTICKING;
        boolean oldDrops = rules.getBoolean(drops);
        int oldSpeed = rules.getInt(speed);
        rules.getRule(drops).set(true, server);
        rules.getRule(speed).set(3, server);
        List<ChangedRules.Change> before = ChangedRules.list(rules);
        rules.getRule(drops).set(false, server);
        rules.getRule(speed).set(7, server);
        List<ChangedRules.Change> after = ChangedRules.list(rules);
        String dropsId = drops.getId();
        String speedId = speed.getId();
        //#endif
        System.out.println("CHANGEDRULES CHECK before: " + before);
        System.out.println("CHANGEDRULES CHECK after: " + after);
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "changedrules");
        server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), "changedrules 99");
        //#if >=1.21.11
        //$ rules.set(drops, oldDrops, server);
        //$ rules.set(speed, oldSpeed, server);
        //#else
        rules.getRule(drops).set(oldDrops, server);
        rules.getRule(speed).set(oldSpeed, server);
        //#endif
        expect(before.stream().noneMatch(c -> c.rule().equals(dropsId) || c.rule().equals(speedId)), "a rule with its default value must not be listed");
        expect(after.contains(new ChangedRules.Change(dropsId, "false", "true")), "the yes/no rule must be listed with both values");
        expect(after.contains(new ChangedRules.Change(speedId, "7", "3")), "the number must be listed with both values");
        expect(after.size() == before.size() + 2, "only the two changed rules must be new");
    }

    private static void expect(boolean ok, String what) {
        if (!ok) throw new IllegalStateException("CHECK FAILED: " + what);
    }
}
