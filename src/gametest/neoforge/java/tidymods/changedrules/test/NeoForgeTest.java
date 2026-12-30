package tidymods.changedrules.test;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.gametest.GameTestHolder;
import net.neoforged.neoforge.gametest.PrefixGameTestTemplate;

@Mod("changedrules_test")
@GameTestHolder("changedrules_test")
@PrefixGameTestTemplate(false)
public final class NeoForgeTest {
    @GameTest(template = "empty")
    public static void check(GameTestHelper helper) {
        Checks.run(helper.getLevel(), helper.absolutePos(net.minecraft.core.BlockPos.ZERO));
        helper.succeed();
    }
}
