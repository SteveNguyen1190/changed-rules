package tidymods.changedrules;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.GameRules;

/** Lists the game rules that differ from their default, with /changedrules. Changes nothing. */
public final class ChangedRules {
    public static final String MOD_ID = "changedrules";
    private static final int PAGE_SIZE = 10;

    public record Change(String rule, String value, String normal) {
    }

    private ChangedRules() {
    }

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, boolean dedicated) {
        var command = Commands.literal("changedrules");
        // In single player the check waits until the command runs, so that the owner of a world without cheats passes.
        if (dedicated) command.requires(source -> source.hasPermission(2));
        dispatcher.register(command
                .executes(context -> show(context.getSource(), 1))
                .then(Commands.argument("page", IntegerArgumentType.integer(1))
                        .executes(context -> show(context.getSource(), IntegerArgumentType.getInteger(context, "page")))));
    }

    /** Every rule the game knows is compared, so rules from other mods are included. */
    public static List<Change> list(GameRules rules) {
        List<Change> changes = new ArrayList<>();
        //#if >=1.21.11
        //$ rules.availableRules().forEach(rule -> compare(rules, rule, changes));
        //#else
        GameRules.visitGameRuleTypes(new GameRules.GameRuleTypeVisitor() {
            @Override
            public <T extends GameRules.Value<T>> void visit(GameRules.Key<T> key, GameRules.Type<T> type) {
                add(changes, key.getId(), rules.getRule(key).serialize(), type.createRule().serialize());
            }
        });
        //#endif
        changes.sort(Comparator.comparing(Change::rule));
        return changes;
    }

    //#if >=1.21.11
    //$ private static <T> void compare(GameRules rules, net.minecraft.world.level.gamerules.GameRule<T> rule, List<Change> changes) {
    //$     add(changes, rule.id(), rules.getAsString(rule), rule.serialize(rule.defaultValue()));
    //$ }
    //#endif

    private static void add(List<Change> changes, String rule, String value, String normal) {
        if (!value.equals(normal)) changes.add(new Change(rule, value, normal));
    }

    /** Operators may use the command, and the owner of a single player world also with cheats off. Guests may not. */
    private static boolean refused(CommandSourceStack source) {
        if (source.hasPermission(2)) return false;
        if (source.getEntity() instanceof ServerPlayer player
                && source.getServer().isSingleplayerOwner(player.getGameProfile())) return false;
        source.sendFailure(Component.literal("Only operators can use this command."));
        return true;
    }

    private static int show(CommandSourceStack source, int page) {
        if (refused(source)) return 0;
        List<Change> changes = list(source.getLevel().getGameRules());
        if (changes.isEmpty()) {
            source.sendSuccess(() -> Component.literal("Every game rule has its default value."), false);
            return 0;
        }
        // Without cheats the game does not know the gamerule command.
        boolean canReset = source.hasPermission(2);
        int pages = (changes.size() + PAGE_SIZE - 1) / PAGE_SIZE;
        int shown = Math.min(page, pages);
        String title = changes.size() + (changes.size() == 1 ? " changed game rule" : " changed game rules")
                + (pages > 1 ? ", page " + shown + " of " + pages : "");
        source.sendSuccess(() -> Component.literal(title).withStyle(ChatFormatting.GOLD), false);
        for (Change change : changes.subList((shown - 1) * PAGE_SIZE, Math.min(shown * PAGE_SIZE, changes.size()))) {
            // Only writes the command into the chat box. The player decides whether to send it.
            String reset = "/gamerule " + change.rule() + " " + change.normal();
            source.sendSuccess(() -> Component.literal(change.rule() + ": " + change.value())
                    .append(Component.literal(" (default " + change.normal() + ")").withStyle(ChatFormatting.GRAY))
                    .withStyle(style -> canReset ? style.withClickEvent(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, reset)) : style), false);
        }
        return changes.size();
    }
}
