package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

public class BlockFurniture extends Block
{
    protected final float height;
    protected final float inset;
    protected final float seatTop;

    // --- ВОТ ЭТИ 6 СТРОК ВСТАВИТЬ СЮДА ---
    public int currentTexture = -1;

    public int getBlockTextureFromSide(int side)
    {
        return currentTexture >= 0 ? currentTexture : blockIndexInTexture;
    }
    // ------------------------------------

    public BlockFurniture(int id, int textureIndex, Material material, float height, float inset, float seatTop)
    {

        super(id, textureIndex, material);
        this.height = height;
        this.inset = inset;
        this.seatTop = seatTop;
        resetBounds();
    }

    // Возвращает "нормальные" границы блока. Вызывается после отрисовки,
    // потому что отрисовка меняет границы по частям.
    public void resetBounds()
    {
        setBlockBounds(inset, 0.0F, inset, 1.0F - inset, height, 1.0F - inset);
    }

    public boolean isSeat()
    {
        return seatTop > 0.0F;
    }

    // Поворот точки (x, z) внутри блока под метаданные.
    // Локальные координаты: спинка/задняя сторона у +Z (meta 0).
    private static float[] rotPoint(int meta, float x, float z)
    {
        switch (meta & 3)
        {
            case 1:
                return new float[] {1.0F - z, x};
            case 2:
                return new float[] {1.0F - x, 1.0F - z};
            case 3:
                return new float[] {z, 1.0F - x};
            default:
                return new float[] {x, z};
        }
    }

    // Поворот коробки: возвращает {minX, minZ, maxX, maxZ}
    public static float[] rot(int meta, float x1, float z1, float x2, float z2)
    {
        float[] a = rotPoint(meta, x1, z1);
        float[] b = rotPoint(meta, x2, z2);
        return new float[] {Math.min(a[0], b[0]), Math.min(a[1], b[1]), Math.max(a[0], b[0]), Math.max(a[1], b[1])};
    }

    // Запоминаем, куда смотрел игрок при установке
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLiving entity)
    {
        int dir = MathHelper.floor_double((double)(entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, dir);
    }

    public void setBlockBoundsBasedOnState(IBlockAccess iblockaccess, int x, int y, int z)
    {
        resetBounds();
    }

    // Коллизия считается из констант, а не из изменяемых полей блока,
    // поэтому отрисовка уже не может её испортить.
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z)
    {
        return AxisAlignedBB.getBoundingBoxFromPool(
            (double)x + (double)inset, (double)y, (double)z + (double)inset,
            (double)x + 1.0D - (double)inset, (double)y + (double)height, (double)z + 1.0D - (double)inset);
    }

    protected void addBox(AxisAlignedBB aabb, ArrayList list, double x1, double y1, double z1, double x2, double y2, double z2)
    {
        AxisAlignedBB box = AxisAlignedBB.getBoundingBoxFromPool(x1, y1, z1, x2, y2, z2);
        if (aabb.intersectsWith(box))
        {
            list.add(box);
        }
    }

    // Коробка в локальных координатах, повёрнутая под meta
    protected void addRotBox(AxisAlignedBB aabb, ArrayList list, int x, int y, int z, int meta,
                             float x1, float y1, float z1, float x2, float y2, float z2)
    {
        float[] r = rot(meta, x1, z1, x2, z2);
        addBox(aabb, list,
            (double)x + (double)r[0], (double)y + (double)y1, (double)z + (double)r[1],
            (double)x + (double)r[2], (double)y + (double)y2, (double)z + (double)r[3]);
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean renderAsNormalBlock()
    {
        return false;
    }

    public int getRenderType()
    {
        return mod_Furniture.furnitureRenderID;
    }

    public boolean blockActivated(World world, int x, int y, int z, EntityPlayer player)
    {
        if (!isSeat())
        {
            return false;
        }
        if (world.multiplayerWorld)
        {
            return true;
        }
        // Уже сидишь на сиденье - встаём
        if (player.ridingEntity instanceof EntitySeat)
        {
            ((EntitySeat)player.ridingEntity).standUp();
            return true;
        }
        // Сидишь на чём-то другом (вагонетка и т.п.) - ничего не делаем
        if (player.ridingEntity != null)
        {
            return true;
        }
        // Место занято - второе сиденье не создаём
        List list = world.getEntitiesWithinAABB(EntitySeat.class,
            AxisAlignedBB.getBoundingBoxFromPool((double)x, (double)y, (double)z, (double)(x + 1), (double)y + 1.5D, (double)(z + 1)));
        if (!list.isEmpty())
        {
            return true;
        }
        EntitySeat seat = new EntitySeat(world, (double)x + 0.5D, (double)y + (double)seatTop, (double)z + 0.5D);
        world.entityJoinedWorld(seat);
        player.mountEntity(seat);
        return true;
    }
}
