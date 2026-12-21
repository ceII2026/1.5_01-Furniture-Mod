package net.minecraft.src;

import java.util.ArrayList;

// Диван и кресло. Кресло (connects = false) всегда с двумя подлокотниками.
// Диван (connects = true) соединяется с соседними диванами, смотрящими в ту же сторону,
// и подлокотники остаются только по краям.
public class BlockSofa extends BlockFurniture
{
    private final boolean connects;

    public BlockSofa(int id, int textureIndex, boolean connects)
    {
        // высота 1.0, без отступа, сиденье на высоте 0.5
        super(id, textureIndex, Material.cloth, 1.0F, 0.0F, 0.5F);
        this.connects = connects;
    }

    // Есть ли такой же диван слева (left = true) или справа от этого блока
    public boolean connected(IBlockAccess world, int x, int y, int z, int meta, boolean left)
    {
        if (!connects)
        {
            return false;
        }
        int dx;
        int dz;
        switch (meta & 3)
        {
            case 0:
                dx = left ? -1 : 1;
                dz = 0;
                break;
            case 1:
                dx = 0;
                dz = left ? -1 : 1;
                break;
            case 2:
                dx = left ? 1 : -1;
                dz = 0;
                break;
            default:
                dx = 0;
                dz = left ? 1 : -1;
                break;
        }
        int nx = x + dx;
        int nz = z + dz;
        return world.getBlockId(nx, y, nz) == blockID && (world.getBlockMetadata(nx, y, nz) & 3) == (meta & 3);
    }

    public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB aabb, ArrayList list)
    {
        int meta = world.getBlockMetadata(x, y, z) & 3;
        // сиденье
        addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.0F, 0.0F, 1.0F, 0.5F, 0.75F);
        // спинка
        addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.0F, 0.75F, 1.0F, 1.0F, 1.0F);
        // подлокотники
        if (!connected(world, x, y, z, meta, true))
        {
            addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.5F, 0.0F, 0.1875F, 0.75F, 0.75F);
        }
        if (!connected(world, x, y, z, meta, false))
        {
            addRotBox(aabb, list, x, y, z, meta, 0.8125F, 0.5F, 0.0F, 1.0F, 0.75F, 0.75F);
        }
    }
}
