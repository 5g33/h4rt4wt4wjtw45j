package com.e.jarfileforloosess.module;

import com.e.jarfileforloosess.JarFileForLoosess;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class ModuleManager {
    public final KillAura killAura = new KillAura();
    public final AimAssist aimAssist = new AimAssist();
    public final TriggerBot triggerBot = new TriggerBot();
    public final TbotwithAim tbotWithAim = new TbotwithAim(aimAssist, triggerBot);
    public final Criticals criticals = new Criticals();
    public final Reach reach = new Reach();
    public final AutoTotem autoTotem = new AutoTotem();
    public final AntiKnockback antiKnockback = new AntiKnockback();
    public final Fly fly = new Fly();
    public final Speed speed = new Speed();
    public final BoatFly boatFly = new BoatFly();
    public final ElytraFly elytraFly = new ElytraFly();
    public final Jesus jesus = new Jesus();
    public final Spider spider = new Spider();
    public final HighJump highJump = new HighJump();
    public final Scaffold scaffold = new Scaffold();
    public final NoFall noFall = new NoFall();
    public final Blink blink = new Blink();
    public final Nuker nuker = new Nuker();
    public final FastBreak fastBreak = new FastBreak();
    public final FastPlace fastPlace = new FastPlace();
    public final AutoTool autoTool = new AutoTool();
    public final XRay xray = new XRay();
    public final ESP esp = new ESP();
    public final ChestEsp chestEsp = new ChestEsp();
    public final Fullbright fullbright = new Fullbright();
    public final Freecam freecam = new Freecam();
    public final AntiAFK antiAfk = new AntiAFK();
    public final LastDrink lastDrink = new LastDrink();
    public final Suicide suicide = new Suicide();

    private final List<Module> all = List.of(
            killAura, tbotWithAim, aimAssist, triggerBot,
            criticals, reach, autoTotem, antiKnockback,
            fly, speed, boatFly, elytraFly,
            jesus, spider, highJump, scaffold,
            noFall, blink, nuker, fastBreak,
            fastPlace, autoTool, xray, esp,
            chestEsp, fullbright, freecam, antiAfk,
            lastDrink, suicide
    );

    public List<Module> all() {
        return Collections.unmodifiableList(all);
    }

    public void tick() {
        for (Module m : all) {
            if (!m.isEnabled()) continue;
            try {
                m.onTick();
            } catch (Throwable t) {
                JarFileForLoosess.LOGGER.error("{} hata verdi ve kapatildi", m.getName(), t);
                m.setEnabled(false);
            }
        }
    }

    /** Klavyeden bir tusa basildiginda cagrilir (oyun ici, ekran acik degilken). */
    public void onKeyPressed(int key) {
        if (key == GLFW.GLFW_KEY_UNKNOWN) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.currentScreen != null || mc.player == null || mc.world == null) return;

        for (Module m : all) {
            if (!m.hasKey() || m.getKey() != key) continue;
            try {
                m.toggle();
            } catch (Throwable t) {
                JarFileForLoosess.LOGGER.error("{} acilirken hata", m.getName(), t);
                m.setEnabled(false);
            }
        }
    }

    private Path keyFile() {
        return FabricLoader.getInstance().getConfigDir().resolve("jarfileforloosess-keybinds.properties");
    }

    public void loadKeys() {
        Path file = keyFile();
        if (!Files.exists(file)) return;

        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            JarFileForLoosess.LOGGER.warn("Keybind dosyasi okunamadi", e);
            return;
        }

        for (Module m : all) {
            String value = props.getProperty(m.getName());
            if (value == null) continue;
            try {
                m.setKey(Integer.parseInt(value.trim()));
            } catch (NumberFormatException ignored) {
            }
        }
    }

    public void saveKeys() {
        Properties props = new Properties();
        for (Module m : all) {
            if (m.hasKey()) {
                props.setProperty(m.getName(), Integer.toString(m.getKey()));
            }
        }
        try (OutputStream out = Files.newOutputStream(keyFile())) {
            props.store(out, "JarFileForLOOSESS keybinds - made by 5g33");
        } catch (IOException e) {
            JarFileForLoosess.LOGGER.warn("Keybind dosyasi yazilamadi", e);
        }
    }
}
