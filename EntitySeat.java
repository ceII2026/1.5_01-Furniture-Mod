package net.minecraft.src;

import net.minecraft.client.Minecraft;
import org.lwjgl.input.Keyboard;

// Невидимое сиденье, на которое садится игрок.
// Её нельзя ударить, она не сохраняется в мире и сама исчезает,
// когда игрок встал или мебель сломали.
public class EntitySeat extends Entity
{
    // Подгонка высоты посадки. Если игрок проваливается в пол, увеличь (например 0.2D).
    // Если игрок парит над сиденьем, уменьши (например -0.2D).
    private static final double MOUNT_OFFSET = 0.0D;

    // Счётчик тиков: первые тики кнопки не проверяем,
    // чтобы не встать сразу, если Shift ещё зажат
    private int life = 0;

    public EntitySeat(World world)
    {
        super(world);
        setSize(0.1F, 0.1F);
    }

    public EntitySeat(World world, double x, double y, double z)
    {
        this(world);
        setPosition(x, y, z);
    }

    protected void entityInit()
    {
    }

    protected void readEntityFromNBT(NBTTagCompound nbttagcompound)
    {
    }

    protected void writeEntityToNBT(NBTTagCompound nbttagcompound)
    {
    }

    public double getMountedYOffset()
    {
        return MOUNT_OFFSET;
    }

    public void onUpdate()
    {
        // Игрок слез или пропал
        if (riddenByEntity == null || riddenByEntity.isDead)
        {
            setEntityDead();
            return;
        }

        // Проверяем, что мебель ещё на месте
        int bx = MathHelper.floor_double(posX);
        int by = MathHelper.floor_double(posY);
        int bz = MathHelper.floor_double(posZ);
        int id = worldObj.getBlockId(bx, by, bz);
        boolean ok = false;
        if (id > 0 && Block.blocksList[id] instanceof BlockFurniture)
        {
            ok = ((BlockFurniture)Block.blocksList[id]).isSeat();
        }
        if (!ok)
        {
            standUp();
            return;
        }

        // Встаём по Shift или пробелу
        life++;
        if (life > 10 && isStandKeyPressed())
        {
            standUp();
        }
    }

    private boolean isStandKeyPressed()
    {
        Minecraft mc = ModLoader.getMinecraftInstance();
        // Если открыт чат или инвентарь, кнопки не считаем
        if (mc != null && mc.currentScreen != null)
        {
            return false;
        }
        return Keyboard.isKeyDown(Keyboard.KEY_LSHIFT) || Keyboard.isKeyDown(Keyboard.KEY_SPACE);
    }

    // Пересадка на другое место: отпускает игрока там, где он сидел,
    // без переноса в сторону (сразу после этого он сядет на новое место)
    public void release()
    {
        if (riddenByEntity != null)
        {
            riddenByEntity.mountEntity(null);
        }
        setEntityDead();
    }

    // Игрок встаёт и переносится на свободное место рядом с мебелью.
    // Сначала пробуем сторону, куда он смотрит (если там стол, берём другую).
    public void standUp()
    {
        Entity rider = riddenByEntity;
        if (rider != null)
        {
            rider.mountEntity(null);

            int bx = MathHelper.floor_double(posX);
            int by = MathHelper.floor_double(posY);
            int bz = MathHelper.floor_double(posZ);
            int start = MathHelper.floor_double((double)(rider.rotationYaw * 4.0F / 360.0F) + 0.5D) & 3;
            int[][] dirs = new int[][] { {0, 1}, {-1, 0}, {0, -1}, {1, 0} };

            for (int i = 0; i < 4; i++)
            {
                int[] d = dirs[(start + i) & 3];
                rider.setLocationAndAngles((double)bx + 0.5D + (double)d[0], (double)by + 0.01D, (double)bz + 0.5D + (double)d[1],
                    rider.rotationYaw, rider.rotationPitch);
                if (worldObj.getCollidingBoundingBoxes(rider, rider.boundingBox).size() == 0)
                {
                    setEntityDead();
                    return;
                }
            }

            // Свободного места нет, остаёмся на сиденье
            rider.setLocationAndAngles(posX, posY + 0.1D, posZ, rider.rotationYaw, rider.rotationPitch);
        }
        setEntityDead();
    }
}
