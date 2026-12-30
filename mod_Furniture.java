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

    // РљРѕРјРѕРґ: С…СЂР°РЅРёР»РёС‰Рµ РЅР° 27 СЏС‡РµРµРє (РєР°Рє СЃСѓРЅРґСѓРє)
    public static final Block dresser = (new BlockDresser(159, 4))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("dresser");

    // РҐРѕР»РѕРґРёР»СЊРЅРёРє: С…СЂР°РЅРёР»РёС‰Рµ РЅР° 27 СЏС‡РµРµРє РёР· Р¶РµР»РµР·Р° (С‚РµРєСЃС‚СѓСЂР° 22 = Р¶РµР»РµР·РЅС‹Р№ Р±Р»РѕРє)
    public static final Block fridge = (new BlockDresser(160, 22, Material.iron))
        .setHardness(3.0F).setResistance(10.0F).setStepSound(Block.soundMetalFootstep).setBlockName("fridge");

    // --- РЎРїР°Р»СЊРЅСЏ, РєСѓС…РЅСЏ, РІР°РЅРЅР°СЏ, РіРѕСЃС‚РёРЅР°СЏ (ID 161-169) ---
    // РҐСЂР°РЅРёР»РёС‰Р° РЅР° 27 СЏС‡РµРµРє (РїРѕСЃР»РµРґРЅРёР№ РїР°СЂР°РјРµС‚СЂ - РІС‹СЃРѕС‚Р°)
    public static final Block bedsideTable = (new BlockDresser(161, 4, Material.wood, 0.875F))
        .setHardness(1.5F).setResistance(3.0F).setStepSound(Block.soundWoodFootstep).setBlockName("bedsideTable");

    public static final Block wardrobe = (new BlockDresser(162, 4, Material.wood, 1.0F))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("wardrobe");

    public static final Block bookcase = (new BlockDresser(163, 4, Material.wood, 1.0F))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("bookcase");

    public static final Block kitchenCounter = (new BlockDresser(164, 4, Material.wood, 1.0F))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundWoodFootstep).setBlockName("kitchenCounter");

    // Р”РµРєРѕСЂР°С‚РёРІРЅС‹Рµ Р±Р»РѕРєРё
    public static final Block sink = (new BlockFurniture(165, 4, Material.wood, 1.0F, 0.0F, 0.0F))
        .setHardness(2.0F).setResistance(5.0F).setStepSound(Block.soundStoneFootstep).setBlockName("sink");

    // РЈРЅРёС‚Р°Р·: Р±РµР»Р°СЏ С€РµСЂСЃС‚СЊ (64), РЅР° РЅРµРіРѕ РјРѕР¶РЅРѕ СЃРµСЃС‚СЊ
    public static final Block toilet = (new BlockFurniture(166, 64, Material.rock, 0.9375F, 0.1875F, 0.5625F))
        .setHardness(1.5F).setResistance(5.0F).setStepSound(Block.soundStoneFootstep).setBlockName("toilet");

    public static final Block bathtub = (new BlockFurniture(167, 64, Material.rock, 0.5F, 0.0F, 0.0F))
        .setHardness(1.5F).setResistance(5.0F).setStepSound(Block.soundStoneFootstep).setBlockName("bathtub");

    public static final Block television = (new BlockFurniture(168, 4, Material.wood, 0.8125F, 0.0625F, 0.0F))
        .setHardness(1.0F).setResistance(3.0F).setStepSound(Block.soundMetalFootstep).setBlockName("television");

    // РљРѕРІС‘СЂ: РєСЂР°СЃРЅР°СЏ С€РµСЂСЃС‚СЊ (129), РїРѕ РЅРµРјСѓ РјРѕР¶РЅРѕ С…РѕРґРёС‚СЊ
    public static final Block carpet = (new BlockCarpet(169, 129))
        .setHardness(0.3F).setResistance(1.0F).setStepSound(Block.soundClothFootstep).setBlockName("carpet");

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
        ModLoader.RegisterBlock(dresser);
        ModLoader.RegisterBlock(fridge);
        ModLoader.RegisterBlock(bedsideTable);
        ModLoader.RegisterBlock(wardrobe);
        ModLoader.RegisterBlock(bookcase);
        ModLoader.RegisterBlock(kitchenCounter);
        ModLoader.RegisterBlock(sink);
        ModLoader.RegisterBlock(toilet);
        ModLoader.RegisterBlock(bathtub);
        ModLoader.RegisterBlock(television);
        ModLoader.RegisterBlock(carpet);

        ModLoader.AddName(cakeTable, "Cake Table");
        ModLoader.AddName(woodenChair, "Wooden Chair");
        ModLoader.AddName(stoneTable, "Stone Table");
        ModLoader.AddName(woodenStool, "Wooden Stool");
        ModLoader.AddName(coffeeTable, "Coffee Table");
        ModLoader.AddName(woodenBench, "Wooden Bench");
        ModLoader.AddName(floorLamp, "Floor Lamp");
        ModLoader.AddName(armchair, "Armchair");
        ModLoader.AddName(sofa, "Sofa");
        ModLoader.AddName(dresser, "Dresser");
        ModLoader.AddName(fridge, "Fridge");
        ModLoader.AddName(bedsideTable, "Bedside Table");
        ModLoader.AddName(wardrobe, "Wardrobe");
        ModLoader.AddName(bookcase, "Bookcase");
        ModLoader.AddName(kitchenCounter, "Kitchen Counter");
        ModLoader.AddName(sink, "Sink");
        ModLoader.AddName(toilet, "Toilet");
        ModLoader.AddName(bathtub, "Bathtub");
        ModLoader.AddName(television, "Television");
        ModLoader.AddName(carpet, "Carpet");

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

        // РЎРєР°РјРµР№РєРё: 5 РґРѕСЃРѕРє РґР°СЋС‚ 2 СЃРєР°РјРµР№РєРё (РїСЂРѕС‰Рµ СЃРѕР±СЂР°С‚СЊ РґР»РёРЅРЅСѓСЋ)
        ModLoader.AddRecipe(new ItemStack(woodenBench, 2), new Object[] {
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

        // РљРѕРјРѕРґ: 7 РґРѕСЃРѕРє Рё СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(dresser, 1), new Object[] {
            "###", "#C#", "# #",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('C'), Block.crate
        });

        // РҐРѕР»РѕРґРёР»СЊРЅРёРє: 8 Р¶РµР»РµР·РЅС‹С… СЃР»РёС‚РєРѕРІ Рё СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(fridge, 1), new Object[] {
            "III", "ICI", "III",
            Character.valueOf('I'), Item.ingotIron,
            Character.valueOf('C'), Block.crate
        });

        // РџСЂРёРєСЂРѕРІР°С‚РЅР°СЏ С‚СѓРјР±РѕС‡РєР°: 5 РґРѕСЃРѕРє Рё СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(bedsideTable, 1), new Object[] {
            "###", "#C#",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('C'), Block.crate
        });

        // РЁРєР°С„: 8 РґРѕСЃРѕРє Рё СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(wardrobe, 1), new Object[] {
            "###", "#C#", "###",
            Character.valueOf('#'), Block.planks,
            Character.valueOf('C'), Block.crate
        });

        // РљРЅРёР¶РЅС‹Р№ С€РєР°С„-С…СЂР°РЅРёР»РёС‰Рµ: РєРЅРёР¶РЅР°СЏ РїРѕР»РєР° Рё СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(bookcase, 1), new Object[] {
            "B", "C",
            Character.valueOf('B'), Block.bookShelf,
            Character.valueOf('C'), Block.crate
        });

        // РљСѓС…РѕРЅРЅР°СЏ С‚СѓРјР±Р°: 3 РєР°РјРЅСЏ, 2 РґРѕСЃРєРё, СЃСѓРЅРґСѓРє
        ModLoader.AddRecipe(new ItemStack(kitchenCounter, 1), new Object[] {
            "SSS", "#C#",
            Character.valueOf('S'), Block.stone,
            Character.valueOf('#'), Block.planks,
            Character.valueOf('C'), Block.crate
        });

        // Р Р°РєРѕРІРёРЅР°: 3 РєР°РјРЅСЏ Рё Р¶РµР»РµР·РЅС‹Р№ СЃР»РёС‚РѕРє
        ModLoader.AddRecipe(new ItemStack(sink, 1), new Object[] {
            " I ", "SSS",
            Character.valueOf('I'), Item.ingotIron,
            Character.valueOf('S'), Block.stone
        });

        // РЈРЅРёС‚Р°Р·: 6 РєР°РјРЅСЏ Рё Р¶РµР»РµР·РЅС‹Р№ СЃР»РёС‚РѕРє
        ModLoader.AddRecipe(new ItemStack(toilet, 1), new Object[] {
            " S ", "SIS", "SSS",
            Character.valueOf('I'), Item.ingotIron,
            Character.valueOf('S'), Block.stone
        });

        // Р’Р°РЅРЅР°: 5 РєР°РјРЅСЏ
        ModLoader.AddRecipe(new ItemStack(bathtub, 1), new Object[] {
            "S S", "SSS",
            Character.valueOf('S'), Block.stone
        });

        // РўРµР»РµРІРёР·РѕСЂ: 4 Р¶РµР»РµР·Р° Рё СЃС‚РµРєР»Рѕ
        ModLoader.AddRecipe(new ItemStack(television, 1), new Object[] {
            "III", "IGI",
            Character.valueOf('I'), Item.ingotIron,
            Character.valueOf('G'), Block.glass
        });

        // РљРѕРІС‘СЂ: 3 С€РµСЂСЃС‚Рё РґР°СЋС‚ 3 РєРѕРІСЂР°
        ModLoader.AddRecipe(new ItemStack(carpet, 3), new Object[] {
            "WWW",
            Character.valueOf('W'), Block.cloth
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
            if (block instanceof BlockFurniture) { BlockFurniture bf = (BlockFurniture)block; int old = bf.currentTexture; if (tex >= 0) bf.currentTexture = tex; rb.renderStandardBlock(block, x, y, z); bf.currentTexture = old; } else if (block instanceof BlockDresser) { BlockDresser bd = (BlockDresser)block; int old = bd.currentTexture; if (tex >= 0) bd.currentTexture = tex; rb.renderStandardBlock(block, x, y, z); bd.currentTexture = old; } else { rb.renderStandardBlock(block, x, y, z); }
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
            // РґРѕСЃРєРё СЃРёРґРµРЅСЊСЏ Рё СЃРїРёРЅРєРё РёРґСѓС‚ РґРѕ РєСЂР°СЏ Р±Р»РѕРєР° С‚Р°Рј, РіРґРµ РµСЃС‚СЊ СЃРѕСЃРµРґРЅСЏСЏ СЃРєР°РјРµР№РєР°,
            // Р° РЅР° РєРѕРЅС†Р°С… РёС… РѕРіСЂР°РЅРёС‡РёРІР°СЋС‚ Р±РѕРєРѕРІРёРЅС‹
            float sx1 = connL ? 0.0F : 0.0625F;
            float sx2 = connR ? 1.0F : 0.9375F;
            // СЃРёРґРµРЅСЊРµ: С‚СЂРё РґРѕСЃРєРё СЃ Р·Р°Р·РѕСЂР°РјРё
            box(rb, block, x, y, z, meta, sx1, 0.4375F, 0.125F, sx2, 0.5F, 0.25F, -1);
            box(rb, block, x, y, z, meta, sx1, 0.4375F, 0.3125F, sx2, 0.5F, 0.4375F, -1);
            box(rb, block, x, y, z, meta, sx1, 0.4375F, 0.5F, sx2, 0.5F, 0.625F, -1);
            // СЃРїРёРЅРєР°: С‚СЂРё РґРѕСЃРєРё, РєР°Р¶РґР°СЏ С‡СѓС‚СЊ РґР°Р»СЊС€Рµ РЅР°Р·Р°Рґ (РЅР°РєР»РѕРЅ)
            box(rb, block, x, y, z, meta, sx1, 0.5625F, 0.625F, sx2, 0.6875F, 0.6875F, -1);
            box(rb, block, x, y, z, meta, sx1, 0.71875F, 0.65625F, sx2, 0.84375F, 0.71875F, -1);
            box(rb, block, x, y, z, meta, sx1, 0.875F, 0.6875F, sx2, 1.0F, 0.75F, -1);
            // Р±РѕРєРѕРІРёРЅС‹ РёР· Р¶РµР»РµР·Р° РїРѕ РєСЂР°СЏРј СЃРєР°РјРµР№РєРё
            if (!connL)
            {
                benchEnd(rb, block, x, y, z, meta, 0.0F, 0.0625F);
            }
            if (!connR)
            {
                benchEnd(rb, block, x, y, z, meta, 0.9375F, 1.0F);
            }
            // РІ СЃРµСЂРµРґРёРЅРµ РґР»РёРЅРЅРѕР№ СЃРєР°РјРµР№РєРё: С‚РѕРЅРєР°СЏ РѕРїРѕСЂР° РїРѕРґ СЃРёРґРµРЅСЊРµРј
            if (connL && connR)
            {
                benchMiddle(rb, block, x, y, z, meta);
            }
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
        else if (block == dresser)
        {
            // РЅРѕР¶РєРё
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.0625F, 0.1875F, 0.125F, 0.1875F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.0625F, 0.9375F, 0.125F, 0.1875F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.8125F, 0.1875F, 0.125F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.8125F, 0.9375F, 0.125F, 0.9375F, -1);
            // РєРѕСЂРїСѓСЃ
            box(rb, block, x, y, z, meta, 0.0F, 0.125F, 0.0625F, 1.0F, 1.0F, 1.0F, -1);
            // РїРµСЂРµРґРЅСЏСЏ РїР°РЅРµР»СЊ СЃ Р·Р°РјРєРѕРј (27 = РїРµСЂРµРґРЅСЏСЏ СЃС‚РѕСЂРѕРЅР° СЃСѓРЅРґСѓРєР°; РµСЃР»Рё РЅРµ С‚Р° С‚РµРєСЃС‚СѓСЂР°, РїРѕСЃС‚Р°РІСЊ 4)
            box(rb, block, x, y, z, meta, 0.0F, 0.125F, 0.0F, 1.0F, 1.0F, 0.0625F, 27);
        }
        else if (block == fridge)
        {
            // РєРѕСЂРїСѓСЃ Рё РґРІРµСЂС†Р°
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.125F, 0.9375F, 1.0F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.0625F, 0.9375F, 1.0F, 0.125F, -1);
            // С‚С‘РјРЅР°СЏ РїРѕР»РѕСЃР° РјРµР¶РґСѓ РјРѕСЂРѕР·РёР»РєРѕР№ Рё С…РѕР»РѕРґРёР»СЊРЅРёРєРѕРј (С‚РµРєСЃС‚СѓСЂР° 37 = РѕР±СЃРёРґРёР°РЅ)
            box(rb, block, x, y, z, meta, 0.0625F, 0.65F, 0.03125F, 0.9375F, 0.7F, 0.0625F, 37);
            // РґРІРµ СЂСѓС‡РєРё
            box(rb, block, x, y, z, meta, 0.75F, 0.75F, 0.03125F, 0.8125F, 0.95F, 0.0625F, 37);
            box(rb, block, x, y, z, meta, 0.75F, 0.3F, 0.03125F, 0.8125F, 0.6F, 0.0625F, 37);
        }
        else if (block == bedsideTable)
        {
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.1875F, 0.1875F, 0.125F, 0.3125F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.1875F, 0.9375F, 0.125F, 0.3125F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0F, 0.8125F, 0.1875F, 0.125F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.8125F, 0.0F, 0.8125F, 0.9375F, 0.125F, 0.9375F, -1);
            // РєРѕСЂРїСѓСЃ, РїРµСЂРµРґРЅСЏСЏ РїР°РЅРµР»СЊ СЃ Р·Р°РјРєРѕРј (27) Рё СЃС‚РѕР»РµС€РЅРёС†Р°
            box(rb, block, x, y, z, meta, 0.0625F, 0.125F, 0.1875F, 0.9375F, 0.75F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.125F, 0.125F, 0.9375F, 0.75F, 0.1875F, 27);
            box(rb, block, x, y, z, meta, 0.0F, 0.75F, 0.0625F, 1.0F, 0.875F, 1.0F, -1);
        }
        else if (block == wardrobe)
        {
            // РєРѕСЂРїСѓСЃ
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.1875F, 1.0F, 1.0F, 1.0F, -1);
            // РґРІРµ РґРІРµСЂС†С‹ (С‚РµРєСЃС‚СѓСЂР° 97 = РґРµСЂРµРІСЏРЅРЅР°СЏ РґРІРµСЂСЊ) Рё СЂСѓС‡РєРё (37 = С‚С‘РјРЅР°СЏ)
            box(rb, block, x, y, z, meta, 0.0625F, 0.0625F, 0.125F, 0.49F, 0.9375F, 0.1875F, 97);
            box(rb, block, x, y, z, meta, 0.51F, 0.0625F, 0.125F, 0.9375F, 0.9375F, 0.1875F, 97);
            box(rb, block, x, y, z, meta, 0.40F, 0.4375F, 0.09375F, 0.4375F, 0.5625F, 0.125F, 37);
            box(rb, block, x, y, z, meta, 0.5625F, 0.4375F, 0.09375F, 0.6F, 0.5625F, 0.125F, 37);
        }
        else if (block == bookcase)
        {
            // РєРѕСЂРїСѓСЃ Рё Р»РёС†РµРІР°СЏ РїР°РЅРµР»СЊ СЃ РєРЅРёРіР°РјРё (35 = РєРЅРёР¶РЅР°СЏ РїРѕР»РєР°)
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.125F, 1.0F, 1.0F, 1.0F, -1);
            box(rb, block, x, y, z, meta, 0.0625F, 0.0625F, 0.0625F, 0.9375F, 0.9375F, 0.125F, 35);
        }
        else if (block == kitchenCounter)
        {
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.0625F, 1.0F, 0.9375F, 1.0F, -1);
            // РґРІРµСЂС†С‹ С€РєР°С„С‡РёРєР° Рё СЂСѓС‡РєРё
            box(rb, block, x, y, z, meta, 0.0625F, 0.0625F, 0.03125F, 0.49F, 0.875F, 0.0625F, 97);
            box(rb, block, x, y, z, meta, 0.51F, 0.0625F, 0.03125F, 0.9375F, 0.875F, 0.0625F, 97);
            box(rb, block, x, y, z, meta, 0.40F, 0.6F, 0.0F, 0.4375F, 0.8F, 0.03125F, 37);
            box(rb, block, x, y, z, meta, 0.5625F, 0.6F, 0.0F, 0.6F, 0.8F, 0.03125F, 37);
            // РєР°РјРµРЅРЅР°СЏ СЃС‚РѕР»РµС€РЅРёС†Р° РІСЂРѕРІРµРЅСЊ СЃ РІРµСЂС…РѕРј Р±Р»РѕРєР°
            box(rb, block, x, y, z, meta, 0.0F, 0.9375F, 0.0F, 1.0F, 1.0F, 1.0F, 1);
        }
        else if (block == sink)
        {
            // С€РєР°С„С‡РёРє С‡СѓС‚СЊ РЅРёР¶Рµ РІРµСЂС…Р° (РЅР° 1/8), С‡С‚РѕР±С‹ РґРЅРѕ СЂР°РєРѕРІРёРЅС‹ РЅРµ СЃРѕРІРїР°РґР°Р»Рѕ РїРѕ РІС‹СЃРѕС‚Рµ СЃ РєРѕСЂРїСѓСЃРѕРј
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.0625F, 1.0F, 0.875F, 1.0F, -1);
            // РґРІРµСЂС†С‹ Рё СЂСѓС‡РєРё
            box(rb, block, x, y, z, meta, 0.0625F, 0.0625F, 0.03125F, 0.49F, 0.8125F, 0.0625F, 97);
            box(rb, block, x, y, z, meta, 0.51F, 0.0625F, 0.03125F, 0.9375F, 0.8125F, 0.0625F, 97);
            box(rb, block, x, y, z, meta, 0.40F, 0.55F, 0.0F, 0.4375F, 0.75F, 0.03125F, 37);
            box(rb, block, x, y, z, meta, 0.5625F, 0.55F, 0.0F, 0.6F, 0.75F, 0.03125F, 37);
            // СЃС‚РѕР»РµС€РЅРёС†Р° СЃ РІС‹СЂРµР·РѕРј: С‡РµС‚С‹СЂРµ Р±РѕСЂС‚Р° РёР· РєР°РјРЅСЏ, РЅРµ РїРµСЂРµСЃРµРєР°СЋС‚СЃСЏ РґСЂСѓРі СЃ РґСЂСѓРіРѕРј
            box(rb, block, x, y, z, meta, 0.0F, 0.875F, 0.0F, 0.25F, 1.0F, 1.0F, 1);
            box(rb, block, x, y, z, meta, 0.75F, 0.875F, 0.0F, 1.0F, 1.0F, 1.0F, 1);
            box(rb, block, x, y, z, meta, 0.25F, 0.875F, 0.0F, 0.75F, 1.0F, 0.25F, 1);
            box(rb, block, x, y, z, meta, 0.25F, 0.875F, 0.75F, 0.75F, 0.9375F, 1.0F, 1);
            // РґРЅРѕ СЂР°РєРѕРІРёРЅС‹ СЃ РІРѕРґРѕР№ (205 = РІРѕРґР°): РµРґРёРЅСЃС‚РІРµРЅРЅР°СЏ РїРѕРІРµСЂС…РЅРѕСЃС‚СЊ РІРЅСѓС‚СЂРё РІС‹СЂРµР·Р°
            box(rb, block, x, y, z, meta, 0.25F, 0.875F, 0.25F, 0.75F, 0.9375F, 0.75F, 205);
            // РєСЂР°РЅ РёР· Р¶РµР»РµР·Р° (22): СЃС‚РѕР№РєР° РЅР° Р·Р°РґРЅРµРј Р±РѕСЂС‚Сѓ, РЅРѕСЃРёРє РЅР°Рґ СЂР°РєРѕРІРёРЅРѕР№ Рё РґРІРµ СЂСѓС‡РєРё
            box(rb, block, x, y, z, meta, 0.46875F, 0.9375F, 0.8125F, 0.53125F, 1.0F, 0.875F, 22);
            box(rb, block, x, y, z, meta, 0.46875F, 0.9375F, 0.5F, 0.53125F, 1.0F, 0.8125F, 22);
            box(rb, block, x, y, z, meta, 0.34375F, 0.9375F, 0.8125F, 0.40625F, 1.0F, 0.875F, 22);
            box(rb, block, x, y, z, meta, 0.59375F, 0.9375F, 0.8125F, 0.65625F, 1.0F, 0.875F, 22);
        }
        else if (block == toilet)
        {
            // РѕСЃРЅРѕРІР°РЅРёРµ Рё С‡Р°С€Р°
            box(rb, block, x, y, z, meta, 0.3125F, 0.0F, 0.25F, 0.6875F, 0.3125F, 0.75F, -1);
            box(rb, block, x, y, z, meta, 0.25F, 0.3125F, 0.1875F, 0.75F, 0.5F, 0.6875F, -1);
            // СЃРёРґРµРЅСЊРµ
            box(rb, block, x, y, z, meta, 0.1875F, 0.5F, 0.125F, 0.8125F, 0.5625F, 0.6875F, -1);
            // Р±Р°С‡РѕРє Рё РєСЂС‹С€РєР° Р±Р°С‡РєР°
            box(rb, block, x, y, z, meta, 0.25F, 0.3125F, 0.6875F, 0.75F, 0.875F, 0.9375F, -1);
            box(rb, block, x, y, z, meta, 0.1875F, 0.875F, 0.625F, 0.8125F, 0.9375F, 1.0F, -1);
        }
        else if (block == bathtub)
        {
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.0F, 1.0F, 0.125F, 1.0F, -1);
            box(rb, block, x, y, z, meta, 0.0F, 0.125F, 0.0F, 0.125F, 0.5F, 1.0F, -1);
            box(rb, block, x, y, z, meta, 0.875F, 0.125F, 0.0F, 1.0F, 0.5F, 1.0F, -1);
            box(rb, block, x, y, z, meta, 0.125F, 0.125F, 0.0F, 0.875F, 0.5F, 0.125F, -1);
            box(rb, block, x, y, z, meta, 0.125F, 0.125F, 0.875F, 0.875F, 0.5F, 1.0F, -1);
            // РІРѕРґР° (205)
            box(rb, block, x, y, z, meta, 0.125F, 0.125F, 0.125F, 0.875F, 0.375F, 0.875F, 205);
        }
        else if (block == television)
        {
            // РЅРѕР¶РєР° (22 = Р¶РµР»РµР·Рѕ), РєРѕСЂРїСѓСЃ (37 = С‚С‘РјРЅС‹Р№) Рё СЌРєСЂР°РЅ (49 = СЃС‚РµРєР»Рѕ)
            box(rb, block, x, y, z, meta, 0.3125F, 0.0F, 0.3125F, 0.6875F, 0.125F, 0.6875F, 22);
            box(rb, block, x, y, z, meta, 0.0625F, 0.125F, 0.3125F, 0.9375F, 0.8125F, 0.5625F, 37);
            box(rb, block, x, y, z, meta, 0.125F, 0.1875F, 0.28125F, 0.875F, 0.75F, 0.3125F, 49);
        }
        else if (block == carpet)
        {
            box(rb, block, x, y, z, meta, 0.0F, 0.0F, 0.0F, 1.0F, 0.0625F, 1.0F, -1);
        }
        else
        {
            return false;
        }
        return true;
    }

    // Р‘РѕРєРѕРІРёРЅР° СЃРєР°РјРµР№РєРё РёР· Р¶РµР»РµР·Р° (С‚РµРєСЃС‚СѓСЂР° 22): РЅРѕР¶РєРё, РїРµСЂРµРєР»Р°РґРёРЅР° Рё РїРѕРґР»РѕРєРѕС‚РЅРёРє
    private void benchEnd(RenderBlocks rb, Block block, int x, int y, int z, int meta, float x1, float x2)
    {
        box(rb, block, x, y, z, meta, x1, 0.0F, 0.125F, x2, 0.6875F, 0.1875F, 22);
        box(rb, block, x, y, z, meta, x1, 0.0F, 0.625F, x2, 0.9375F, 0.6875F, 22);
        box(rb, block, x, y, z, meta, x1, 0.375F, 0.1875F, x2, 0.4375F, 0.625F, 22);
        box(rb, block, x, y, z, meta, x1, 0.6875F, 0.125F, x2, 0.75F, 0.625F, 22);
    }

    // РћРїРѕСЂР° РїРѕСЃРµСЂРµРґРёРЅРµ РґР»РёРЅРЅРѕР№ СЃРєР°РјРµР№РєРё
    private void benchMiddle(RenderBlocks rb, Block block, int x, int y, int z, int meta)
    {
        box(rb, block, x, y, z, meta, 0.46875F, 0.0F, 0.125F, 0.53125F, 0.4375F, 0.1875F, 22);
        box(rb, block, x, y, z, meta, 0.46875F, 0.0F, 0.625F, 0.53125F, 0.4375F, 0.6875F, 22);
        box(rb, block, x, y, z, meta, 0.46875F, 0.375F, 0.1875F, 0.53125F, 0.4375F, 0.625F, 22);
    }

    // Р’РµСЂРЅСѓС‚СЊ РЅРѕСЂРјР°Р»СЊРЅС‹Рµ РіСЂР°РЅРёС†С‹ Р±Р»РѕРєР° РїРѕСЃР»Рµ РѕС‚СЂРёСЃРѕРІРєРё
    private void resetBlockBounds(Block block)
    {
        if (block instanceof BlockFurniture)
        {
            ((BlockFurniture)block).resetBounds();
        }
        else if (block instanceof BlockDresser)
        {
            ((BlockDresser)block).resetBounds();
        }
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
        resetBlockBounds(block);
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

        resetBlockBounds(block);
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
