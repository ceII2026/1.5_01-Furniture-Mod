package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;

public class BlockFurniture extends Block
{
    // Р вЂ™РЎвЂ№РЎРѓР С•РЎвЂљР В° Р В±Р В»Р С•Р С”Р В° Р С‘ Р С•РЎвЂљРЎРѓРЎвЂљРЎС“Р С— Р С•РЎвЂљ Р С”РЎР‚Р В°РЎвЂР Р† (Р Т‘Р В»РЎРЏ Р С”Р С•Р В»Р В»Р С‘Р В·Р С‘Р С‘ Р С‘ Р Р†РЎвЂ№Р Т‘Р ВµР В»Р ВµР Р…Р С‘РЎРЏ)
    protected final float height;
    protected final float inset;
    // Р вЂ™РЎвЂ№РЎРѓР С•РЎвЂљР В° РЎРѓР С‘Р Т‘Р ВµР Р…РЎРЉРЎРЏ Р Р…Р В°Р Т‘ Р Р…Р С‘Р В·Р С•Р С Р В±Р В»Р С•Р С”Р В°. 0 = Р Р…Р В° РЎРЊРЎвЂљР С•РЎвЂљ Р В±Р В»Р С•Р С” РЎРѓР ВµРЎРѓРЎвЂљРЎРЉ Р Р…Р ВµР В»РЎРЉР В·РЎРЏ
    protected final float seatTop;

        public int currentTexture = -1; public int getBlockTextureFromSide(int side) { return currentTexture >= 0 ? currentTexture : blockIndexInTexture; }
    public BlockFurniture(int id, int textureIndex, Material material, float height, float inset, float seatTop)
    {
        super(id, textureIndex, material);
        this.height = height;
        this.inset = inset;
        this.seatTop = seatTop;
        resetBounds();
    }

    // Р вЂ™Р С•Р В·Р Р†РЎР‚Р В°РЎвЂ°Р В°Р ВµРЎвЂљ "Р Р…Р С•РЎР‚Р СР В°Р В»РЎРЉР Р…РЎвЂ№Р Вµ" Р С–РЎР‚Р В°Р Р…Р С‘РЎвЂ РЎвЂ№ Р В±Р В»Р С•Р С”Р В°. Р вЂ™РЎвЂ№Р В·РЎвЂ№Р Р†Р В°Р ВµРЎвЂљРЎРѓРЎРЏ Р С—Р С•РЎРѓР В»Р Вµ Р С•РЎвЂљРЎР‚Р С‘РЎРѓР С•Р Р†Р С”Р С‘,
    // Р С—Р С•РЎвЂљР С•Р СРЎС“ РЎвЂЎРЎвЂљР С• Р С•РЎвЂљРЎР‚Р С‘РЎРѓР С•Р Р†Р С”Р В° Р СР ВµР Р…РЎРЏР ВµРЎвЂљ Р С–РЎР‚Р В°Р Р…Р С‘РЎвЂ РЎвЂ№ Р С—Р С• РЎвЂЎР В°РЎРѓРЎвЂљРЎРЏР С.
    public void resetBounds()
    {
        setBlockBounds(inset, 0.0F, inset, 1.0F - inset, height, 1.0F - inset);
    }

    public boolean isSeat()
    {
        return seatTop > 0.0F;
    }

    // Р СџР С•Р Р†Р С•РЎР‚Р С•РЎвЂљ РЎвЂљР С•РЎвЂЎР С”Р С‘ (x, z) Р Р†Р Р…РЎС“РЎвЂљРЎР‚Р С‘ Р В±Р В»Р С•Р С”Р В° Р С—Р С•Р Т‘ Р СР ВµРЎвЂљР В°Р Т‘Р В°Р Р…Р Р…РЎвЂ№Р Вµ.
    // Р вЂєР С•Р С”Р В°Р В»РЎРЉР Р…РЎвЂ№Р Вµ Р С”Р С•Р С•РЎР‚Р Т‘Р С‘Р Р…Р В°РЎвЂљРЎвЂ№: РЎРѓР С—Р С‘Р Р…Р С”Р В°/Р В·Р В°Р Т‘Р Р…РЎРЏРЎРЏ РЎРѓРЎвЂљР С•РЎР‚Р С•Р Р…Р В° РЎС“ +Z (meta 0).
    protected static float[] rotPoint(int meta, float x, float z)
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

    // Р СџР С•Р Р†Р С•РЎР‚Р С•РЎвЂљ Р С”Р С•РЎР‚Р С•Р В±Р С”Р С‘: Р Р†Р С•Р В·Р Р†РЎР‚Р В°РЎвЂ°Р В°Р ВµРЎвЂљ {minX, minZ, maxX, maxZ}
    public static float[] rot(int meta, float x1, float z1, float x2, float z2)
    {
        float[] a = rotPoint(meta, x1, z1);
        float[] b = rotPoint(meta, x2, z2);
        return new float[] {Math.min(a[0], b[0]), Math.min(a[1], b[1]), Math.max(a[0], b[0]), Math.max(a[1], b[1])};
    }

    // Р вЂ”Р В°Р С—Р С•Р СР С‘Р Р…Р В°Р ВµР С, Р С”РЎС“Р Т‘Р В° РЎРѓР СР С•РЎвЂљРЎР‚Р ВµР В» Р С‘Р С–РЎР‚Р С•Р С” Р С—РЎР‚Р С‘ РЎС“РЎРѓРЎвЂљР В°Р Р…Р С•Р Р†Р С”Р Вµ
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLiving entity)
    {
        int dir = MathHelper.floor_double((double)(entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, dir);
        sinkIntoCarpet(world, x, y, z, dir);
    }

    // Р вЂўРЎРѓР В»Р С‘ Р В±Р В»Р С•Р С” Р С—Р С•РЎРѓРЎвЂљР В°Р Р†Р С‘Р В»Р С‘ Р Р…Р В° Р С”Р С•Р Р†РЎвЂРЎР‚, Р С•Р Р… Р В·Р В°Р Р…Р С‘Р СР В°Р ВµРЎвЂљ Р СР ВµРЎРѓРЎвЂљР С• Р С”Р С•Р Р†РЎР‚Р В° (Р С”Р В°Р С” Р Р…Р В° РЎРѓР Р…Р ВµР С–РЎС“),
    // РЎвЂЎРЎвЂљР С•Р В±РЎвЂ№ Р Р…Р Вµ Р Р†Р С‘РЎРѓР ВµРЎвЂљРЎРЉ Р Р† Р Р†Р С•Р В·Р Т‘РЎС“РЎвЂ¦Р Вµ Р Р…Р В° Р Р†РЎвЂ№РЎРѓР С•РЎвЂљР Вµ РЎвЂ Р ВµР В»Р С•Р С–Р С• Р В±Р В»Р С•Р С”Р В°.
    public static void sinkIntoCarpet(World world, int x, int y, int z, int dir)
    {
        if (y <= 0 || world.getBlockId(x, y - 1, z) != mod_Furniture.carpet.blockID)
        {
            return;
        }
        int id = world.getBlockId(x, y, z);
        world.setBlockAndMetadataWithNotify(x, y - 1, z, id, dir);
        world.setBlockWithNotify(x, y, z, 0);
    }

    public void setBlockBoundsBasedOnState(IBlockAccess iblockaccess, int x, int y, int z)
    {
        resetBounds();
    }

    // Р С™Р С•Р В»Р В»Р С‘Р В·Р С‘РЎРЏ РЎРѓРЎвЂЎР С‘РЎвЂљР В°Р ВµРЎвЂљРЎРѓРЎРЏ Р С‘Р В· Р С”Р С•Р Р…РЎРѓРЎвЂљР В°Р Р…РЎвЂљ, Р В° Р Р…Р Вµ Р С‘Р В· Р С‘Р В·Р СР ВµР Р…РЎРЏР ВµР СРЎвЂ№РЎвЂ¦ Р С—Р С•Р В»Р ВµР в„– Р В±Р В»Р С•Р С”Р В°,
    // Р С—Р С•РЎРЊРЎвЂљР С•Р СРЎС“ Р С•РЎвЂљРЎР‚Р С‘РЎРѓР С•Р Р†Р С”Р В° РЎС“Р В¶Р Вµ Р Р…Р Вµ Р СР С•Р В¶Р ВµРЎвЂљ Р ВµРЎвЂ Р С‘РЎРѓР С—Р С•РЎР‚РЎвЂљР С‘РЎвЂљРЎРЉ.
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

    // Р С™Р С•РЎР‚Р С•Р В±Р С”Р В° Р Р† Р В»Р С•Р С”Р В°Р В»РЎРЉР Р…РЎвЂ№РЎвЂ¦ Р С”Р С•Р С•РЎР‚Р Т‘Р С‘Р Р…Р В°РЎвЂљР В°РЎвЂ¦, Р С—Р С•Р Р†РЎвЂРЎР‚Р Р…РЎС“РЎвЂљР В°РЎРЏ Р С—Р С•Р Т‘ meta
    protected void addRotBox(AxisAlignedBB aabb, ArrayList list, int x, int y, int z, int meta,
                             float x1, float y1, float z1, float x2, float y2, float z2)
    {
        float[] r = rot(meta, x1, z1, x2, z2);
        addBox(aabb, list,
            (double)x + (double)r[0], (double)y + (double)y1, (double)z + (double)r[1],
            (double)x + (double)r[2], (double)y + (double)y2, (double)z + (double)r[3]);
    }

    // Р С™РЎС“Р Т‘Р В° РЎРѓР В°Р Т‘Р С‘РЎвЂљРЎРѓРЎРЏ Р С‘Р С–РЎР‚Р С•Р С”: РЎвЂ Р ВµР Р…РЎвЂљРЎР‚ РЎРѓР С‘Р Т‘Р ВµР Р…РЎРЉРЎРЏ Р Р†Р Р…РЎС“РЎвЂљРЎР‚Р С‘ Р В±Р В»Р С•Р С”Р В° (Р В»Р С•Р С”Р В°Р В»РЎРЉР Р…РЎвЂ№Р Вµ x, z) Р С—Р С•Р Т‘ Р С—Р С•Р Р†Р С•РЎР‚Р С•РЎвЂљ meta.
    // Р СџР С• РЎС“Р СР С•Р В»РЎвЂЎР В°Р Р…Р С‘РЎР‹ РЎвЂ Р ВµР Р…РЎвЂљРЎР‚ Р В±Р В»Р С•Р С”Р В°. Р вЂќР С‘Р Р†Р В°Р Р…, РЎРѓР С”Р В°Р СР ВµР в„–Р С”Р В° Р С‘ РЎРѓРЎвЂљРЎС“Р В» Р С—Р ВµРЎР‚Р ВµР С•Р С—РЎР‚Р ВµР Т‘Р ВµР В»РЎРЏРЎР‹РЎвЂљ РЎРЊРЎвЂљР С•.
    protected float[] seatCenter(int meta)
    {
        return new float[] {0.5F, 0.5F};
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

        if (player.ridingEntity instanceof EntitySeat)
        {
            EntitySeat current = (EntitySeat)player.ridingEntity;
            // Р СњР В°Р В¶Р В°Р В»Р С‘ Р Р…Р В° РЎвЂљР С• Р В¶Р Вµ Р СР ВµРЎРѓРЎвЂљР С•, Р Р…Р В° Р С”Р С•РЎвЂљР С•РЎР‚Р С•Р С РЎРѓР С‘Р Т‘Р С‘Р С - Р Р†РЎРѓРЎвЂљР В°РЎвЂР С
            if (MathHelper.floor_double(current.posX) == x
                && MathHelper.floor_double(current.posY) == y
                && MathHelper.floor_double(current.posZ) == z)
            {
                current.standUp();
                return true;
            }
            // Р вЂќРЎР‚РЎС“Р С–Р С•Р Вµ Р СР ВµРЎРѓРЎвЂљР С• Р В·Р В°Р Р…РЎРЏРЎвЂљР С• - Р С•РЎРѓРЎвЂљР В°РЎвЂР СРЎРѓРЎРЏ РЎвЂљР В°Р С, Р С–Р Т‘Р Вµ РЎРѓР С‘Р Т‘Р ВµР В»Р С‘
            if (isSeatTaken(world, x, y, z))
            {
                return true;
            }
            // Р вЂќРЎР‚РЎС“Р С–Р С•Р Вµ Р СР ВµРЎРѓРЎвЂљР С• РЎРѓР Р†Р С•Р В±Р С•Р Т‘Р Р…Р С• - Р С—Р ВµРЎР‚Р ВµРЎРѓР В°Р В¶Р С‘Р Р†Р В°Р ВµР СРЎРѓРЎРЏ
            current.release();
            sitDown(world, x, y, z, player);
            return true;
        }

        // Р РЋР С‘Р Т‘Р С‘РЎв‚¬РЎРЉ Р Р…Р В° РЎвЂЎРЎвЂР С-РЎвЂљР С• Р Т‘РЎР‚РЎС“Р С–Р С•Р С (Р Р†Р В°Р С–Р С•Р Р…Р ВµРЎвЂљР С”Р В° Р С‘ РЎвЂљ.Р С—.) - Р Р…Р С‘РЎвЂЎР ВµР С–Р С• Р Р…Р Вµ Р Т‘Р ВµР В»Р В°Р ВµР С
        if (player.ridingEntity != null)
        {
            return true;
        }

        if (!isSeatTaken(world, x, y, z))
        {
            sitDown(world, x, y, z, player);
        }
        return true;
    }

    // Р вЂўРЎРѓРЎвЂљРЎРЉ Р В»Р С‘ РЎС“Р В¶Р Вµ РЎРѓР С‘Р Т‘Р ВµР Р…РЎРЉР Вµ (РЎвЂљР С• Р ВµРЎРѓРЎвЂљРЎРЉ Р С”РЎвЂљР С•-РЎвЂљР С• РЎРѓР С‘Р Т‘Р С‘РЎвЂљ) Р Р…Р В° РЎРЊРЎвЂљР С•Р С Р В±Р В»Р С•Р С”Р Вµ
    private boolean isSeatTaken(World world, int x, int y, int z)
    {
        List list = world.getEntitiesWithinAABB(EntitySeat.class,
            AxisAlignedBB.getBoundingBoxFromPool((double)x, (double)y, (double)z, (double)(x + 1), (double)y + 1.5D, (double)(z + 1)));
        return !list.isEmpty();
    }

    // Р РЋР С•Р В·Р Т‘Р В°РЎвЂРЎвЂљ РЎРѓР С‘Р Т‘Р ВµР Р…РЎРЉР Вµ Р Р† РЎвЂ Р ВµР Р…РЎвЂљРЎР‚Р Вµ Р С—Р С•Р Т‘РЎС“РЎв‚¬Р С”Р С‘ Р С‘ РЎРѓР В°Р В¶Р В°Р ВµРЎвЂљ Р Р…Р В° Р Р…Р ВµР С–Р С• Р С‘Р С–РЎР‚Р С•Р С”Р В°
    private void sitDown(World world, int x, int y, int z, EntityPlayer player)
    {
        float[] c = seatCenter(world.getBlockMetadata(x, y, z) & 3);
        EntitySeat seat = new EntitySeat(world, (double)x + (double)c[0], (double)y + (double)seatTop, (double)z + (double)c[1]);
        world.entityJoinedWorld(seat);
        player.mountEntity(seat);
    }
}
