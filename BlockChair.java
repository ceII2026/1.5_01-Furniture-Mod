package net.minecraft.src;

import java.util.ArrayList;

public class BlockChair extends BlockFurniture
{
    public BlockChair(int id, int textureIndex)
    {
        // высота 1.0, отступ 0.125, сиденье на высоте 0.5625
        super(id, textureIndex, Material.wood, 1.0F, 0.125F, 0.5625F);
    }

    // Границы спинки по метаданным: {minX, minZ, maxX, maxZ}
    // 0 = игрок смотрел на юг, стул смотрит на север, спинка с южной стороны, и так по кругу
    public static float[] backrest(int meta)
    {
        switch (meta & 3)
        {
            case 0:
                return new float[] {0.125F, 0.75F, 0.875F, 0.875F};
            case 1:
                return new float[] {0.125F, 0.125F, 0.25F, 0.875F};
            case 2:
                return new float[] {0.125F, 0.125F, 0.875F, 0.25F};
            default:
                return new float[] {0.75F, 0.125F, 0.875F, 0.875F};
        }
    }

    // Запоминаем, куда смотрел игрок при установке.
    // Если стул не поворачивается, значит в твоей версии метод называется иначе:
    // посмотри, как он назван в классе BlockPumpkin или BlockFurnace.
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLiving entity)
    {
        int dir = MathHelper.floor_double((double)(entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, dir);
    }

    // Коллизия из двух частей: ножки + сиденье и отдельно спинка
    public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB aabb, ArrayList list)
    {
        int meta = world.getBlockMetadata(x, y, z) & 3;
        addBox(aabb, list,
            (double)x + 0.125D, (double)y, (double)z + 0.125D,
            (double)x + 0.875D, (double)y + 0.5625D, (double)z + 0.875D);
        float[] b = backrest(meta);
        addBox(aabb, list,
            (double)x + (double)b[0], (double)y + 0.5625D, (double)z + (double)b[1],
            (double)x + (double)b[2], (double)y + 1.0D, (double)z + (double)b[3]);
    }
}
