package net.minecraft.src;

import java.util.Map;
import org.lwjgl.opengl.GL11;

public class mod_Furniture extends BaseMod
{
    public static int furnitureRenderID;

    // (id, С‚РµРєСЃС‚СѓСЂР°, РјР°С‚РµСЂРёР°Р», РІС‹СЃРѕС‚Р°, РѕС‚СЃС‚СѓРї РѕС‚ РєСЂР°С‘РІ, РІС‹СЃРѕС‚Р° СЃРёРґРµРЅСЊСЏ; 0 = СЃРµСЃС‚СЊ РЅРµР»СЊР·СЏ)
    public static final Block cakeTable = (new BlockFurniture(150, 4, Material.wood, 1.0F, 0.0F, 0.0F))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("cakeTable");

    public static final Block woodenChair = (new BlockChair(151, 4))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("woodenChair");

    public static final Block stoneTable = (new BlockFurniture(152, 1, Material.rock, 1.0F, 0.0F, 0.0F))
        .setHardness(2.5F).setResistance(10.0F).setStepSound(Block.soundStoneFootstep).setBlockName("stoneTable");

    public static final Block woodenStool = (new BlockFurniture(153, 4, Material.wood, 0.5F, 0.125F, 0.5F))
        .setHardness(1.5F).setResistance(3.0F).setStepSound(Block.soundWoodFootstep).setBlockName("woodenStool");

    public static final Block coffeeTable = (new BlockFurniture(154, 4, Material.wood, 0.5F, 0.0F, 0.0F))
        .setHardness(1.5F).setResistance(3.0F).setStepSound(Block.soundWoodFootstep).setBlockName("coffeeTable");

    public static final Block woodenBench = (new BlockBench(155, 4))
        .setHardness(1.5F).setResistance(3.0F).setStepSound(Block.soundWoodFootstep).setBlockName("woodenBench");

    // РўРѕСЂС€РµСЂ СЃРІРµС‚РёС‚СЃСЏ РєР°Рє С„Р°РєРµР» (0.9375)
    public static final Block floorLamp = (new BlockFurniture(156, 4, Material.wood, 1.0F, 0.3125F, 0.0F))
        .setHardness(1.0F).setResistance(3.0F).setStepSound(Block.soundWoodFootstep).setLightValue(0.9375F).setBlockName("floorLamp");

    // 129 = РєСЂР°СЃРЅР°СЏ С€РµСЂСЃС‚СЊ. Р•СЃР»Рё С‚РµРєСЃС‚СѓСЂР° РЅРµ С‚Р°, РїРѕСЃС‚Р°РІСЊ 64 (Р±РµР»Р°СЏ С€РµСЂСЃС‚СЊ)
    public static final Block armchair = (new BlockSofa(157, 129, false))
        .setHardness(0.8F).setResistance(2.0F).setStepSound(Block.soundClothFootstep).setBlockName("armchair");

    public static final Block sofa = (new BlockSofa(158, 129, true))
        .setHardness(0.8F).setResistance(2.0F).setStepSound(Block.soundClothFootstep).setBlockName("sofa");

    // Р РµР¶РёРј РѕС‚СЂРёСЃРѕРІРєРё: false = РІ РјРёСЂРµ, true = РІ РёРЅРІРµРЅС‚Р°СЂРµ/РІ СЂСѓРєРµ
    private boolean inventoryMode = false;
    private Tessellator invTess = null;

    public mod_Furniture()
    {
        furnitureRenderID = ModLoader.getUniqueBlockModelID(this, true);

        ModLoader.RegisterBlock(cakeTable);
        ModLoader.RegisterBlock(woodenChair);
        ModLoader.RegisterBlock(stoneTable);
        ModLoader.RegisterBlock(woodenStool);
        ModLoader.RegisterBlock(coffeeTable);
        ModLoader.RegisterBlock(woodenBench);
        ModLoader.RegisterBlock(floorLamp);
        ModLoader.RegisterBlock(armchair);
        ModLoader.RegisterBlock(sofa);

        ModLoader.AddName(cakeTable, "Cake Table");
        ModLoader.AddName(woodenChair, "Wooden Chair");
        ModLoader.AddName(stoneTable, "Stone Table");
        ModLoader.AddName(woodenStool, "Wooden Stool");
        ModLoader.AddName(coffeeTable, "Coffee Table");
        ModLoader.AddName(woodenBench, "Wooden Bench");
        ModLoader.AddName(floorLamp, "Floor Lamp");
        ModLoader.AddName(armchair, "Armchair");
        ModLoader.AddName(sofa, "Sofa");

        ModLoader.AddRecipe(new ItemStack(cakeTable, 1), new Object[] {
            "###", " X ", " X ",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('X'), Item.stick
        });

        ModLoader.AddRecipe(new ItemStack(woodenChair, 1), new Object[] {
            "#  ", "## ", "XX ",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('X'), Item.stick
        });

        ModLoader.AddRecipe(new ItemStack(stoneTable, 1), new Object[] {
            "###", " X ", " X ",
            Character.valueOf('#'), Block.stone,
            Character.valueOf('X'), Block.cobblestone
        });

        ModLoader.AddRecipe(new ItemStack(woodenStool, 1), new Object[] {
            "   ", "###", "X X",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('X'), Item.stick
        });

        // Р–СѓСЂРЅР°Р»СЊРЅС‹Р№ СЃС‚РѕР»РёРє: 3 РґРѕСЃРєРё СЃРІРµСЂС…Сѓ Рё 4 РїР°Р»РєРё
        ModLoader.AddRecipe(new ItemStack(coffeeTable, 1), new Object[] {
            "###", "X X", "X X",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('X'), Item.stick
        });

        // РЎРєР°РјРµР№РєР°: 5 РґРѕСЃРѕРє
        ModLoader.AddRecipe(new ItemStack(woodenBench, 1), new Object[] {
            "###", "# #",
            Character.valueOf('#'), Block.planks
        });

        // РўРѕСЂС€РµСЂ: С„Р°РєРµР», РїР°Р»РєР°, РґРѕСЃРєР°
        ModLoader.AddRecipe(new ItemStack(floorLamp, 1), new Object[] {
            "T", "X", "#",
            Character.valueOf('T'), Block.torchWood,
            Character.valueOf('X'), Item.stick,
            Character.valueOf('#'), Block.planks
        });

        // РљСЂРµСЃР»Рѕ: 4 С€РµСЂСЃС‚Рё Рё 2 РґРѕСЃРєРё (С€РµСЂСЃС‚СЊ Р»СЋР±РѕРіРѕ С†РІРµС‚Р°)
        ModLoader.AddRecipe(new ItemStack(armchair, 1), new Object[] {
            "W  ", "WWW", "# #",
            Character.valueOf('W'), Block.cloth,
            Character.valueOf('#'), Block.planks
        });

        // Р”РёРІР°РЅ: 6 С€РµСЂСЃС‚Рё Рё 2 РґРѕСЃРєРё
        ModLoader.AddRecipe(new ItemStack(sofa, 1), new Object[] {
            "WWW", "WWW", "# #",
            Character.valueOf('W'), Block.cloth,
            Character.valueOf('#'), Block.planks
        });
    }

    // РќРµРІРёРґРёРјС‹Р№ СЂРµРЅРґРµСЂРµСЂ РґР»СЏ СЃРёРґРµРЅСЊСЏ
    public void AddRenderer(Map map)
    {
        map.put(EntitySeat.class, new RenderSeat());
    }

    // РћРґРЅР° С‡Р°СЃС‚СЊ РјРµР±РµР»Рё. РљРѕРѕСЂРґРёРЅР°С‚С‹ РІ Р»РѕРєР°Р»СЊРЅРѕР№ СЃРёСЃС‚РµРјРµ (СЃРїРёРЅРєР° Сѓ +Z), meta РїРѕРІРѕСЂР°С‡РёРІР°РµС‚ РµС‘.
    // tex >= 0: РЅР°СЂРёСЃРѕРІР°С‚СЊ СЌС‚Сѓ С‡Р°СЃС‚СЊ СЃ СѓРєР°Р·Р°РЅРЅРѕР№ С‚РµРєСЃС‚СѓСЂРѕР№, РёРЅР°С‡Рµ С‚РµРєСЃС‚СѓСЂРѕР№ СЃР°РјРѕРіРѕ Р±Р»РѕРєР°.
       private void box(RenderBlocks rb, Block block, int x, int y, int z, int meta,
                     float x1, float y1, float z1, float x2, float y2, float z2, int tex)
    {
        float[] r = BlockFurniture.rot(meta, x1, z1, x2, z2);
        if (inventoryMode)
        {
            renderInvPart(rb, block, r[0], y1, r[1], r[2], y2, r[3], invTess, tex);
        }
        else
        {
            block.setBlockBounds(r[0], y1, r[1], r[2], y2, r[3]);
            BlockFurniture bf = (BlockFurniture)block;
            int old = bf.currentTexture;
            if (tex >= 0)
            {
                bf.currentTexture = tex;
            }
            rb.renderStandardBlock(block, x, y, z);
            bf.currentTexture = old;
        }
     }

    // Р’СЃСЏ С„РѕСЂРјР° РјРµР±РµР»Рё. Р’РѕР·РІСЂР°С‰Р°РµС‚ false, РµСЃР»Рё Р±Р»РѕРє РЅРµ РЅР°С€.
    private boolean renderShape(RenderBlocks rb, Block block, int x, int y, int z, int meta, boolean connL, boolean connR)
    {
        if (block == cakeTable || block == stoneTable)
        {
            // РќРѕР¶РєР° Рё СЃС‚РѕР»РµС€РЅРёС†Р° РІСЂРѕРІРµРЅСЊ СЃ РІРµСЂС…РѕРј Р±Р»РѕРєР° (С‡С‚РѕР±С‹ С‚РѕСЂС‚ СЃС‚РѕСЏР» РІРїР»РѕС‚РЅСѓСЋ)
            box(rb, block, x, y, z, meta, 0.375F, 0.0F, 0.375F, 0.625F, 0.875F, 0.625F, -1);
            box(rb, block, x, y, z, meta, 0.0F, 0.875F, 0.0F, 1.0F, 1.0F, 1.0F, -1);
        }
        else if (block == coffeeTable)
        {
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.0625F, 0.1875F, 0.4375F, 0.1875F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.0625F, 0.9375F, 0.4375F, 0.1875F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.8125F, 0.1875F, 0.4375F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.8125F, 0.9375F, 0.4375F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.0F, 0.4375F, 0.0F, 1.0F, 0.5F, 1.0F, -1);
        }
        else if (block == woodenChair)
        {
            box(rb, block, x, y, z, meta, 0.125F, 0.0F, 0.125F, 0.25F, 0.4375F, 0.25F, -1);
            box(rb, block, x, y, z, meta, 0.75F, 0.0F, 0.125F, 0.875F, 0.4375F, 0.25F, -1);
            box(rb, block, x, y, z, meta, 0.125F, 0.0F, 0.75F, 0.25F, 0.4375F, 0.875F, -1);
            box(rb, block, x, y, z, meta, 0.75F, 0.0F, 0.75F, 0.875F, 0.4375F, 0.875F, -1);
            // СЃРёРґРµРЅСЊРµ
            box(rb, block, x, y, z, meta, 0.125F, 0.4375F, 0.125F, 0.875F, 0.5625F, 0.875F, -1);
            // СЃРїРёРЅРєР°
            box(rb, block, x, y, z, meta, 0.125F, 0.5625F, 0.75F, 0.875F, 1.0F, 0.875F, -1);
        }
        else if (block == woodenStool)
        {
            box(rb, block, x, y, z, meta, 0.1875F, 0.0F, 0.1875F, 0.3125F, 0.375F, 0.3125F, -1);
            box(rb, block, x, y, z, meta, 0.6875F, 0.0F, 0.1875F, 0.8125F, 0.375F, 0.3125F, -1);
            box(rb, block, x, y, z, meta, 0.1875F, 0.0F, 0.6875F, 0.3125F, 0.375F, 0.8125F, -1);
            box(rb, block, x, y, z, meta, 0.6875F, 0.0F, 0.6875F, 0.8125F, 0.375F, 0.8125F, -1);
            box(rb, block, x, y, z, meta, 0.125F, 0.375F, 0.125F, 0.875F, 0.5F, 0.875F, -1);
        }
        else if (block == woodenBench)
        {
            // 4 РЅРѕР¶РєРё Рё РґР»РёРЅРЅРѕРµ СЃРёРґРµРЅСЊРµ РЅР° РІСЃСЋ С€РёСЂРёРЅСѓ Р±Р»РѕРєР°
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.25F, 0.1875F, 0.4375F, 0.375F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.25F, 0.9375F, 0.4375F, 0.375F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.625F, 0.1875F, 0.4375F, 0.75F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.625F, 0.9375F, 0.4375F, 0.75F, -1);
            box(rb, block, x, y, z, meta, 0.0F, 0.4375F, 0.1875F, 1.0F, 0.5F, 0.8125F, -1);
        }
        else if (block == floorLamp)
        {
            // РѕСЃРЅРѕРІР°РЅРёРµ, СЃС‚РѕР№РєР° Рё СЃРІРµС‚СЏС‰РёР№СЃСЏ РїР»Р°С„РѕРЅ (С‚РµРєСЃС‚СѓСЂР° 105 = СЃРІРµС‚СЏС‰РёР№СЃСЏ РєР°РјРµРЅСЊ)
            box(rb, block, x, y, z, meta, 0.25F, 0.0F, 0.25F, 0.75F, 0.0625F, 0.75F, -1);
            box(rb, block, x, y, z, meta, 0.4375F, 0.0625F, 0.4375F, 0.5625F, 0.6875F, 0.5625F, -1);
            box(rb, block, x, y, z, meta, 0.3125F, 0.6875F, 0.3125F, 0.6875F, 1.0F, 0.6875F, 105);
        }
        else if (block == armchair || block == sofa)
        {
            // РґРµСЂРµРІСЏРЅРЅС‹Рµ РЅРѕР¶РєРё (С‚РµРєСЃС‚СѓСЂР° 4 = РґРѕСЃРєРё)
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.0F, 0.125F, 0.125F, 0.125F, 4);
            box(rb, block, x, y, z, meta, 0.875F, 0.0F, 0.0F, 1.0F, 0.125F, 0.125F, 4);
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.875F, 0.125F, 0.125F, 1.0F, 4);
            box(rb, block, x, y, z, meta, 0.875F, 0.0F, 0.875F, 1.0F, 0.125F, 1.0F, 4);
            // СЃРёРґРµРЅСЊРµ
            box(rb, block, x, y, z, meta, 0.0F, 0.125F, 0.0F, 1.0F, 0.5F, 0.75F, -1);
            // СЃРїРёРЅРєР°
            box(rb, block, x, y, z, meta, 0.0F, 0.125F, 0.75F, 1.0F, 1.0F, 1.0F, -1);
            // РїРѕРґР»РѕРєРѕС‚РЅРёРєРё (Сѓ РґРёРІР°РЅР° РѕСЃС‚Р°СЋС‚СЃСЏ С‚РѕР»СЊРєРѕ РїРѕ РєСЂР°СЏРј)
            if (!connL)
            {
                box(rb, block, x, y, z, meta, 0.0F, 0.5F, 0.0F, 0.1875F, 0.75F, 0.75F, -1);
            }
            if (!connR)
            {
                box(rb, block, x, y, z, meta, 0.8125F, 0.5F, 0.0F, 1.0F, 0.75F, 0.75F, -1);
            }
        }
        else
        {
            return false;
        }
        return true;
    }

    public boolean RenderWorldBlock(RenderBlocks renderblocks, IBlockAccess iblockaccess, int x, int y, int z, Block block, int modelID)
    {
        if (modelID != furnitureRenderID)
        {
            return false;
        }

        int meta = iblockaccess.getBlockMetadata(x, y, z) & 3;
        boolean connL = false;
        boolean connR = false;
        if (block instanceof BlockSofa)
        {
            connL = ((BlockSofa)block).connected(iblockaccess, x, y, z, meta, true);
            connR = ((BlockSofa)block).connected(iblockaccess, x, y, z, meta, false);
        }

        inventoryMode = false;
        boolean drawn = renderShape(renderblocks, block, x, y, z, meta, connL, connR);

        // Р’Р°Р¶РЅРѕ: РІРµСЂРЅСѓС‚СЊ РЅРѕСЂРјР°Р»СЊРЅС‹Рµ РіСЂР°РЅРёС†С‹ Р±Р»РѕРєР°
        if (block instanceof BlockFurniture)
        {
            ((BlockFurniture)block).resetBounds();
        }
        return drawn;
    }

    public void RenderInvBlock(RenderBlocks renderblocks, Block block, int metadata, int modelID)
    {
        if (modelID != furnitureRenderID)
        {
            return;
        }

        inventoryMode = true;
        invTess = Tessellator.instance;
        renderShape(renderblocks, block, 0, 0, 0, 0, false, false);
        inventoryMode = false;

        if (block instanceof BlockFurniture)
        {
            ((BlockFurniture)block).resetBounds();
        }
    }

    private void renderInvPart(RenderBlocks rb, Block block, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, Tessellator t, int tex)
    {
        block.setBlockBounds(minX, minY, minZ, maxX, maxY, maxZ);
        GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
        t.startDrawingQuads();
        t.setNormal(0.0F, -1.0F, 0.0F);
        rb.renderBottomFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(0));
        t.draw();
        t.startDrawingQuads();
        t.setNormal(0.0F, 1.0F, 0.0F);
        rb.renderTopFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(1));
        t.draw();
        t.startDrawingQuads();
        t.setNormal(0.0F, 0.0F, -1.0F);
        rb.renderEastFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(2));
        t.draw();
        t.startDrawingQuads();
        t.setNormal(0.0F, 0.0F, 1.0F);
        rb.renderWestFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(3));
        t.draw();
        t.startDrawingQuads();
        t.setNormal(-1.0F, 0.0F, 0.0F);
        rb.renderNorthFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(4));
        t.draw();
        t.startDrawingQuads();
        t.setNormal(1.0F, 0.0F, 0.0F);
        rb.renderSouthFace(block, 0.0D, 0.0D, 0.0D, tex >= 0 ? tex : block.getBlockTextureFromSide(5));
        t.draw();
        GL11.glTranslatef(0.5F, 0.5F, 0.5F);
    }

    public String Version()
    {
        return "1.5_01";
    }
}
