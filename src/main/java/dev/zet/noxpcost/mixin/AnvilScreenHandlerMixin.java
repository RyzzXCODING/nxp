package dev.zet.noxpcost.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Mencegat AnvilMenu#onTake, yaitu method yang dipanggil tepat ketika
 * pemain mengambil hasil item dari anvil. Di dalam method itu game
 * normalnya memanggil player.giveExperienceLevels(-levelCost) untuk
 * mengurangi XP sesuai biaya perbaikan/rename/gabung item.
 *
 * Mixin ini me-redirect pemanggilan giveExperienceLevels() HANYA di
 * dalam method onTake milik AnvilMenu menjadi no-op, jadi XP pemain
 * tidak berkurang sama sekali, tapi hasil item tetap keluar dan
 * efek/sound anvil tetap jalan seperti biasa.
 */
@Mixin(AnvilMenu.class)
public class AnvilScreenHandlerMixin {

    @Redirect(
            method = "onTake",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/player/Player;giveExperienceLevels(I)V"
            )
    )
    private void noxpcost$cancelAnvilXpCost(Player player, int levels) {
        // Sengaja dikosongkan: batalkan pengurangan level XP dari anvil.
    }
}
