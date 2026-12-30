package net.minecraft.src;

import java.util.Random;

// Р В РІР‚ВР В Р’В»Р В РЎвЂўР В РЎвЂќ-Р РЋРІР‚В¦Р РЋР вЂљР В Р’В°Р В Р вЂ¦Р В РЎвЂР В Р’В»Р В РЎвЂР РЋРІР‚В°Р В Р’Вµ Р В Р вЂ¦Р В Р’В° 27 Р РЋР РЏР РЋРІР‚РЋР В Р’ВµР В Р’ВµР В РЎвЂќ (Р В РЎвЂќР В РЎвЂўР В РЎВР В РЎвЂўР В РўвЂ, Р РЋРІР‚В¦Р В РЎвЂўР В Р’В»Р В РЎвЂўР В РўвЂР В РЎвЂР В Р’В»Р РЋР Р‰Р В Р вЂ¦Р В РЎвЂР В РЎвЂќ, Р РЋРІвЂљВ¬Р В РЎвЂќР В Р’В°Р РЋРІР‚С›, Р РЋРІР‚С™Р РЋРЎвЂњР В РЎВР В Р’В±Р В РЎвЂўР РЋРІР‚РЋР В РЎвЂќР В Р’В° Р В РЎвЂ Р РЋРІР‚С™.Р В РўвЂ.).
// Р В Р’ВР РЋР С“Р В РЎвЂ”Р В РЎвЂўР В Р’В»Р РЋР Р‰Р В Р’В·Р РЋРЎвЂњР В Р’ВµР РЋРІР‚С™ Р В РЎвЂР В Р вЂ¦Р В Р вЂ Р В Р’ВµР В Р вЂ¦Р РЋРІР‚С™Р В Р’В°Р РЋР вЂљР РЋР Р‰ Р В РЎвЂўР В Р’В±Р РЋРІР‚в„–Р РЋРІР‚РЋР В Р вЂ¦Р В РЎвЂўР В РЎвЂ“Р В РЎвЂў Р РЋР С“Р РЋРЎвЂњР В Р вЂ¦Р В РўвЂР РЋРЎвЂњР В РЎвЂќР В Р’В°, Р В РЎвЂ”Р В РЎвЂўР РЋР РЉР РЋРІР‚С™Р В РЎвЂўР В РЎВР РЋРЎвЂњ Р В РЎвЂўР В РЎвЂќР В Р вЂ¦Р В РЎвЂў Р РЋРЎвЂњ Р В Р вЂ¦Р В Р’ВµР В РЎвЂ“Р В РЎвЂў Р РЋРІР‚С™Р В Р’В°Р В РЎвЂќР В РЎвЂўР В Р’Вµ Р В Р’В¶Р В Р’Вµ, Р В РЎвЂќР В Р’В°Р В РЎвЂќ Р РЋРЎвЂњ Р РЋР С“Р РЋРЎвЂњР В Р вЂ¦Р В РўвЂР РЋРЎвЂњР В РЎвЂќР В Р’В°.
public class BlockDresser extends BlockContainer
{
    private Random random = new Random();
    private final float height;

        public int currentTexture = -1; public int getBlockTextureFromSide(int side) { return currentTexture >= 0 ? currentTexture : blockIndexInTexture; }
    public BlockDresser(int id, int textureIndex)
    {
        this(id, textureIndex, Material.wood, 1.0F);
    }

    public BlockDresser(int id, int textureIndex, Material material)
    {
        this(id, textureIndex, material, 1.0F);
    }

    // height - Р В Р вЂ Р РЋРІР‚в„–Р РЋР С“Р В РЎвЂўР РЋРІР‚С™Р В Р’В° Р В Р’В±Р В Р’В»Р В РЎвЂўР В РЎвЂќР В Р’В° Р В РўвЂР В Р’В»Р РЋР РЏ Р В РЎвЂќР В РЎвЂўР В Р’В»Р В Р’В»Р В РЎвЂР В Р’В·Р В РЎвЂР В РЎвЂ Р В РЎвЂ Р В Р вЂ Р РЋРІР‚в„–Р В РўвЂР В Р’ВµР В Р’В»Р В Р’ВµР В Р вЂ¦Р В РЎвЂР РЋР РЏ
    public BlockDresser(int id, int textureIndex, Material material, float height)
    {
        super(id, textureIndex, material);
        this.height = height;
        resetBounds();
    }

    // Р В РЎСљР В РЎвЂўР РЋР вЂљР В РЎВР В Р’В°Р В Р’В»Р РЋР Р‰Р В Р вЂ¦Р РЋРІР‚в„–Р В Р’Вµ Р В РЎвЂ“Р РЋР вЂљР В Р’В°Р В Р вЂ¦Р В РЎвЂР РЋРІР‚В Р РЋРІР‚в„– Р В Р’В±Р В Р’В»Р В РЎвЂўР В РЎвЂќР В Р’В° (Р В РЎвЂўР РЋРІР‚С™Р РЋР вЂљР В РЎвЂР РЋР С“Р В РЎвЂўР В Р вЂ Р В РЎвЂќР В Р’В° Р В РЎВР В Р’ВµР В Р вЂ¦Р РЋР РЏР В Р’ВµР РЋРІР‚С™ Р В РЎвЂР РЋРІР‚В¦ Р В РЎвЂ”Р В РЎвЂў Р РЋРІР‚РЋР В Р’В°Р РЋР С“Р РЋРІР‚С™Р РЋР РЏР В РЎВ)
    public void resetBounds()
    {
        setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, height, 1.0F);
    }

    public void setBlockBoundsBasedOnState(IBlockAccess iblockaccess, int x, int y, int z)
    {
        resetBounds();
    }

    public AxisAlignedBB getCollisionBoundingBoxFromPool(World world, int x, int y, int z)
    {
        return AxisAlignedBB.getBoundingBoxFromPool((double)x, (double)y, (double)z, (double)(x + 1), (double)y + (double)height, (double)(z + 1));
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

    // Р В РІР‚в„ўР В РЎВР В Р’ВµР РЋР С“Р РЋРІР‚С™Р В Р’Вµ Р РЋР С“ Р В Р’В±Р В Р’В»Р В РЎвЂўР В РЎвЂќР В РЎвЂўР В РЎВ Р РЋР С“Р В РЎвЂўР В Р’В·Р В РўвЂР В Р’В°Р РЋРІР‚ВР РЋРІР‚С™Р РЋР С“Р РЋР РЏ Р РЋРІР‚В¦Р РЋР вЂљР В Р’В°Р В Р вЂ¦Р В РЎвЂР В Р’В»Р В РЎвЂР РЋРІР‚В°Р В Р’Вµ Р РЋР С“Р РЋРЎвЂњР В Р вЂ¦Р В РўвЂР РЋРЎвЂњР В РЎвЂќР В Р’В°
    protected TileEntity getBlockEntity()
    {
        return new TileEntityChest();
    }

    // Р В РЎСџР В Р’ВµР РЋР вЂљР В Р’ВµР В РўвЂР В Р вЂ¦Р РЋР РЏР РЋР РЏ Р РЋР С“Р РЋРІР‚С™Р В РЎвЂўР РЋР вЂљР В РЎвЂўР В Р вЂ¦Р В Р’В° Р РЋР С“Р В РЎВР В РЎвЂўР РЋРІР‚С™Р РЋР вЂљР В РЎвЂР РЋРІР‚С™ Р В Р вЂ¦Р В Р’В° Р В РЎвЂР В РЎвЂ“Р РЋР вЂљР В РЎвЂўР В РЎвЂќР В Р’В°
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLiving entity)
    {
        int dir = MathHelper.floor_double((double)(entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, dir);
        BlockFurniture.sinkIntoCarpet(world, x, y, z, dir);
    }

    public boolean blockActivated(World world, int x, int y, int z, EntityPlayer player)
    {
        if (world.multiplayerWorld)
        {
            return true;
        }
        TileEntity te = world.getBlockTileEntity(x, y, z);
        if (te instanceof TileEntityChest)
        {
            player.displayGUIChest((TileEntityChest)te);
        }
        return true;
    }

    // Р В РЎСџР РЋР вЂљР В РЎвЂ Р В РЎвЂ”Р В РЎвЂўР В Р’В»Р В РЎвЂўР В РЎВР В РЎвЂќР В Р’Вµ Р В Р вЂ Р В Р’ВµР РЋРІР‚В°Р В РЎвЂ Р В Р вЂ Р РЋРІР‚в„–Р В РЎвЂ”Р В Р’В°Р В РўвЂР В Р’В°Р РЋР вЂ№Р РЋРІР‚С™ Р В Р вЂ¦Р В Р’В° Р В Р’В·Р В Р’ВµР В РЎВР В Р’В»Р РЋР вЂ№
    public void onBlockRemoval(World world, int x, int y, int z)
    {
        TileEntity te = world.getBlockTileEntity(x, y, z);
        if (te instanceof TileEntityChest)
        {
            TileEntityChest chest = (TileEntityChest)te;
            for (int slot = 0; slot < chest.getSizeInventory(); slot++)
            {
                ItemStack stack = chest.getStackInSlot(slot);
                if (stack == null)
                {
                    continue;
                }
                float fx = random.nextFloat() * 0.8F + 0.1F;
                float fy = random.nextFloat() * 0.8F + 0.1F;
                float fz = random.nextFloat() * 0.8F + 0.1F;
                while (stack.stackSize > 0)
                {
                    int n = random.nextInt(21) + 10;
                    if (n > stack.stackSize)
                    {
                        n = stack.stackSize;
                    }
                    stack.stackSize -= n;
                    EntityItem item = new EntityItem(world,
                        (double)((float)x + fx), (double)((float)y + fy), (double)((float)z + fz),
                        new ItemStack(stack.itemID, n, stack.getItemDamage()));
                    float speed = 0.05F;
                    item.motionX = (double)((float)random.nextGaussian() * speed);
                    item.motionY = (double)((float)random.nextGaussian() * speed + 0.2F);
                    item.motionZ = (double)((float)random.nextGaussian() * speed);
                    world.entityJoinedWorld(item);
                }
            }
        }
        super.onBlockRemoval(world, x, y, z);
    }
}
