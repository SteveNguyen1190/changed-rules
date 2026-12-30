package tidymods.changedrules.test;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.gametest.GameTestHolder;

@Mod("changedrules_test")
@GameTestHolder("changedrules_test")
public final class ForgeTest {
    @GameTest(template = "changedrules_test:empty")
    public static void check(GameTestHelper helper) {
        Checks.run(helper.getLevel(), helper.absolutePos(net.minecraft.core.BlockPos.ZERO));
        helper.succeed();
    }
}
