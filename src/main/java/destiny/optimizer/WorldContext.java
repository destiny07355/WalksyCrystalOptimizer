package destiny.optimizer;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

/** Static helpers for world queries used by crystal placement logic. */
public class WorldContext {

    public static boolean isObsidianOrBedrock(World world, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.BEDROCK);
    }

    public static boolean canPlaceCrystal(World world, BlockPos block) {
        if (!isObsidianOrBedrock(world, block)) return false;
        BlockPos up1 = block.up(1);
        BlockPos up2 = block.up(2);
        if (!world.isAir(up1)) return false;
        if (!world.isAir(up2)) return false;
        Box box = new Box(
                block.getX(),     block.getY() + 1, block.getZ(),
                block.getX() + 1, block.getY() + 3, block.getZ() + 1
        );
        List<Entity> entities = world.getOtherEntities(null, box);
        return entities.isEmpty();
    }

    public static boolean isBlock(World world, BlockPos pos, Block... blocks) {
        BlockState state = world.getBlockState(pos);
        for (Block block : blocks) {
            if (state.isOf(block)) return true;
        }
        return false;
    }
}

