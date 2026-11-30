package dev.zet.noxpcost.mixin;

import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Mencegat Player#onEnchantmentPerformed, yaitu method yang dipanggil
 * ketika pemain menyelesaikan satu opsi enchant di enchanting table.
 * Normalnya di sinilah level XP pemain dikurangi sesuai biaya enchant
 * (lewat pengurangan langsung pada field experienceLevel).
 *
 * Mixin ini menolak argumen biaya XP (level) menjadi 0 pada method
 * onEnchantmentPerformed, jadi tidak ada level XP yang terpotong, tapi
 * enchant tetap diterapkan ke item dan lapis lazuli tetap terpakai
 * seperti biasa. Method ini hanya dipanggil dari EnchantmentMenu saat
 * enchant dilakukan, jadi XP dari sumber lain (mob, penambangan, dll)
 * tidak terpengaruh.
 */
@Mixin(Player.class)
public class EnchantmentScreenHandlerMixin {

    @ModifyVariable(
            method = "onEnchantmentPerformed",
            index = 2,
            at = @At("HEAD")
    )
    private int noxpcost$cancelEnchantXpCost(int level) {
        // Biaya XP diatur ke 0: tidak ada level XP yang terpotong dari enchanting table.
        return 0;
    }
}
