
package net.dnaioll.tutorialmod.item.custom;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FluteItem extends Item {

    public FluteItem(Properties properties) {
        super(properties);
    }

    private static final float[] NOTES = {
            0.5F, 0.5612F, 0.6299F, 0.6674F, 0.7492F, 0.8409F, 0.9439F, 1.0F
    };
    private int currentNote = 0;

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand) {

        if (!level.isClientSide()) {
            level.playSound(
                    null,
                    player.blockPosition(),
                    SoundEvents.NOTE_BLOCK_FLUTE.value(),
                    SoundSource.PLAYERS,
                    1.0F,
                    NOTES[currentNote]
            );
            currentNote++;
            if (currentNote >= NOTES.length) {
                currentNote = 0;
            }
        }

        return InteractionResultHolder.sidedSuccess(
                player.getItemInHand(hand),
                level.isClientSide()
        );
    }
}
