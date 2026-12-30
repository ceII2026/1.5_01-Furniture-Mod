package net.minecraft.src;

import java.util.ArrayList;

// РЎРєР°РјРµР№РєР° РєР°Рє РІ РїР°СЂРєРµ: СЃРёРґРµРЅСЊРµ РёР· РґРѕСЃРѕРє, СЃРїРёРЅРєР° РёР· РґРІСѓС… РїР»Р°РЅРѕРє,
// РїРѕ РєСЂР°СЏРј Р±РѕРєРѕРІРёРЅС‹ СЃ РїРѕРґР»РѕРєРѕС‚РЅРёРєР°РјРё. РЎРєР°РјРµР№РєРё РІ СЂСЏРґ СЃРѕРµРґРёРЅСЏСЋС‚СЃСЏ РІ РѕРґРЅСѓ РґР»РёРЅРЅСѓСЋ,
// Р±РѕРєРѕРІРёРЅС‹ РѕСЃС‚Р°СЋС‚СЃСЏ С‚РѕР»СЊРєРѕ РїРѕ РєСЂР°СЏРј.
public class BlockBench extends BlockSofa
{
    public BlockBench(int id, int textureIndex)
    {
        // РґРµСЂРµРІРѕ, РІС‹СЃРѕС‚Р° 1.0, СЃРёРґРµРЅСЊРµ РЅР° РІС‹СЃРѕС‚Рµ 0.5, СЃРѕРµРґРёРЅСЏРµС‚СЃСЏ
        super(id, textureIndex, Material.wood, 1.0F, 0.5F, true);
    }

    // РЎРёРґРµРЅСЊРµ Сѓ СЃРєР°РјРµР№РєРё РёРґС‘С‚ РѕС‚ z = 0.125 РґРѕ 0.625, СЃР°РґРёРјСЃСЏ РїРѕ РµРіРѕ С†РµРЅС‚СЂСѓ
    protected float[] seatCenter(int meta)
    {
        return rotPoint(meta, 0.5F, 0.375F);
    }

    public void getCollidingBoundingBoxes(World world, int x, int y, int z, AxisAlignedBB aabb, ArrayList list)
    {
        int meta = world.getBlockMetadata(x, y, z) & 3;
        // СЃРёРґРµРЅСЊРµ
        addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.0F, 0.125F, 1.0F, 0.5F, 0.6875F);
        // СЃРїРёРЅРєР°
        addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.5F, 0.625F, 1.0F, 1.0F, 0.75F);
        // РїРѕРґР»РѕРєРѕС‚РЅРёРєРё РїРѕ РєСЂР°СЏРј
        if (!connected(world, x, y, z, meta, true))
        {
            addRotBox(aabb, list, x, y, z, meta, 0.0F, 0.5F, 0.125F, 0.125F, 0.75F, 0.6875F);
        }
        if (!connected(world, x, y, z, meta, false))
        {
            addRotBox(aabb, list, x, y, z, meta, 0.875F, 0.5F, 0.125F, 1.0F, 0.75F, 0.6875F);
        }
    }
}
