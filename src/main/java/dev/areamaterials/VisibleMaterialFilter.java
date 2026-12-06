package dev.areamaterials;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

/** Potentially visible surfaces of the finished placement, independent of the player's camera. */
public final class VisibleMaterialFilter {
    private static final Direction[] SIDES = Direction.values();
    private final PlacementSnapshot snapshot;
    private final BlockPos.MutableBlockPos neighborPos = new BlockPos.MutableBlockPos();

    public VisibleMaterialFilter(PlacementSnapshot snapshot) {
        this.snapshot = snapshot;
    }

    public boolean isVisible(BlockState state, BlockPos pos) {
        for (Direction side : SIDES) {
            neighborPos.setWithOffset(pos, side);
            // Read the whole chosen placement: the selection boundary is not a cut in the building.
            BlockState neighbor = snapshot.stateAt(neighborPos);
            // Leaves can have holes in their texture even when graphics settings cull some faces.
            if (neighbor.getBlock() instanceof LeavesBlock || Block.shouldRenderFace(state, neighbor, side)) {
                return true;
            }
        }
        return false;
    }
}
