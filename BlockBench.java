package net.minecraft.src;

import java.util.ArrayList;

// Скамейка: длинная сторона на всю ширину блока, поэтому соседние скамейки смыкаются
public class BlockBench extends BlockFurniture
{
    public BlockBench(int id, int textureIndex)
    {
        // высота 0.5, без отступа, сиденье на высоте 0.5
        super(id, textureIndex, Material.wood, 0.5F, 0.0F, 0.5F);
    }

    public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB aabb, ArrayList list)
    {
        int meta = world.getBlockMetadata(x, y, z) & 3;
        addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.0F, 0.1875F, 1.0F, 0.5F, 0.8125F);
    }
}
