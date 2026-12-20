package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

public class BlockFurniture extends Block
{
    // Высота блока и отступ от краёв (для коллизии и выделения)
    protected final float height;
    protected final float inset;
    // Высота сиденья над низом блока. 0 = на этот блок сесть нельзя
    protected final float seatTop;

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
