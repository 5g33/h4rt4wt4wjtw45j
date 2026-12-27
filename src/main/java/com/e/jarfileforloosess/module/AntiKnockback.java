package com.e.jarfileforloosess.module;

/**
 * Mantik mixin/ClientPlayNetworkHandlerMixin icinde: sunucudan gelen
 * hiz paketi oyuncunun hizini degistirirse eski hiz geri yuklenir.
 */
public class AntiKnockback extends Module {
    public AntiKnockback() {
        super("AntiKnockback", "Ignores knockback from hits");
    }
}
