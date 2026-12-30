package tidymods.changedrules.test;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public final class FabricTest implements FabricGameTest {
    @GameTest(template = EMPTY_STRUCTURE)
    public void check(GameTestHelper helper) {
        Checks.run(helper.getLevel(), helper.absolutePos(net.minecraft.core.BlockPos.ZERO));
        helper.succeed();
    }
}
