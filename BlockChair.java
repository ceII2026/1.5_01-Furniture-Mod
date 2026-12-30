package net.minecraft.src;

import java.util.ArrayList;

public class BlockChair extends BlockFurniture
{
    public BlockChair(int id, int textureIndex)
    {
        // РІС‹СЃРѕС‚Р° 1.0, РѕС‚СЃС‚СѓРї 0.125, СЃРёРґРµРЅСЊРµ РЅР° РІС‹СЃРѕС‚Рµ 0.5625
        super(id, textureIndex, Material.wood, 1.0F, 0.125F, 0.5625F);
    }

    // Р“СЂР°РЅРёС†С‹ СЃРїРёРЅРєРё РїРѕ РјРµС‚Р°РґР°РЅРЅС‹Рј: {minX, minZ, maxX, maxZ}
    // 0 = РёРіСЂРѕРє СЃРјРѕС‚СЂРµР» РЅР° СЋРі, СЃС‚СѓР» СЃРјРѕС‚СЂРёС‚ РЅР° СЃРµРІРµСЂ, СЃРїРёРЅРєР° СЃ СЋР¶РЅРѕР№ СЃС‚РѕСЂРѕРЅС‹, Рё С‚Р°Рє РїРѕ РєСЂСѓРіСѓ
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

    // Р—Р°РїРѕРјРёРЅР°РµРј, РєСѓРґР° СЃРјРѕС‚СЂРµР» РёРіСЂРѕРє РїСЂРё СѓСЃС‚Р°РЅРѕРІРєРµ.
    // Р•СЃР»Рё СЃС‚СѓР» РЅРµ РїРѕРІРѕСЂР°С‡РёРІР°РµС‚СЃСЏ, Р·РЅР°С‡РёС‚ РІ С‚РІРѕРµР№ РІРµСЂСЃРёРё РјРµС‚РѕРґ РЅР°Р·С‹РІР°РµС‚СЃСЏ РёРЅР°С‡Рµ:
    // РїРѕСЃРјРѕС‚СЂРё, РєР°Рє РѕРЅ РЅР°Р·РІР°РЅ РІ РєР»Р°СЃСЃРµ BlockPumpkin РёР»Рё BlockFurnace.
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLiving entity)
    {
        int dir = MathHelper.floor_double((double)(entity.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
        world.setBlockMetadataWithNotify(x, y, z, dir);
        sinkIntoCarpet(world, x, y, z, dir);
    }

    // РЎР°РґРёРјСЃСЏ РїРѕ С†РµРЅС‚СЂСѓ СЃРёРґРµРЅСЊСЏ, РїРµСЂРµРґ СЃРїРёРЅРєРѕР№
    protected float[] seatCenter(int meta)
    {
        return rotPoint(meta, 0.5F, 0.4375F);
    }

    // РљРѕР»Р»РёР·РёСЏ РёР· РґРІСѓС… С‡Р°СЃС‚РµР№: РЅРѕР¶РєРё + СЃРёРґРµРЅСЊРµ Рё РѕС‚РґРµР»СЊРЅРѕ СЃРїРёРЅРєР°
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
