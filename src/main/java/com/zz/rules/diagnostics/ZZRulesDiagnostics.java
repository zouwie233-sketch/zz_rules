package com.zz.rules.diagnostics;

import com.zz.rules.ZZRules;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public final class ZZRulesDiagnostics {
    private static final Set<String> ONCE_KEYS = new HashSet<>();
    private static int genericSpellLogs = 0;
    private static int genericIronEntityLogs = 0;

    private ZZRulesDiagnostics() {
    }

    public static void logOnce(String key, String message, Object... args) {
        synchronized (ONCE_KEYS) {
            if (!ONCE_KEYS.add(key)) {
                return;
            }
        }
        ZZRules.LOGGER.info("[ZZ Rules {}] " + message, prependVersion(args));
    }

    public static void logInfo(String message, Object... args) {
        ZZRules.LOGGER.info("[ZZ Rules {}] " + message, prependVersion(args));
    }

    public static void logWarn(String message, Object... args) {
        ZZRules.LOGGER.warn("[ZZ Rules {}] " + message, prependVersion(args));
    }

    private static Object[] prependVersion(Object[] args) {
        Object[] out = new Object[args.length + 1];
        out[0] = ZZRules.VERSION;
        System.arraycopy(args, 0, out, 1, args.length);
        return out;
    }

    public static void tell(Player player, String message) {
        if (player != null) {
            player.displayClientMessage(Component.literal("[ZZ Rules] " + message), false);
        }
    }

    public static String safeClassName(Object object) {
        return object == null ? "<null>" : object.getClass().getName();
    }

    public static String safeEntityType(Entity entity) {
        if (entity == null) {
            return "<null>";
        }
        ResourceLocation key = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType());
        return key == null ? String.valueOf(entity.getType()) : key.toString();
    }

    public static String safeItemKey(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return "<empty>";
        }
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return key == null ? String.valueOf(stack.getItem()) : key.toString();
    }

    public static boolean looksLikeIronsObject(Object object) {
        String cls = safeClassName(object).toLowerCase(Locale.ROOT);
        return cls.contains("ironsspellbooks") || cls.contains("redspace");
    }

    public static boolean isBallLightningId(String id) {
        return id != null && id.toLowerCase(Locale.ROOT).contains("ball_lightning");
    }

    public static boolean isBallLightningObject(Object object) {
        String cls = safeClassName(object).toLowerCase(Locale.ROOT);
        return cls.contains("balllightning") || cls.contains("ball_lightning");
    }

    public static boolean looksLikeIronsEntity(Entity entity) {
        String cls = safeClassName(entity).toLowerCase(Locale.ROOT);
        String type = safeEntityType(entity).toLowerCase(Locale.ROOT);
        return cls.contains("ironsspellbooks") || cls.contains("balllightning") || cls.contains("lightning") || type.contains("irons_spellbooks") || type.contains("ball_lightning") || type.contains("lightning");
    }

    public static String readSpellId(Object spell) {
        if (spell == null) {
            return "<null-spell>";
        }
        Object result = invokeNoArg(spell, "getSpellId");
        if (result != null) {
            return String.valueOf(result);
        }
        result = invokeNoArg(spell, "getSpellResource");
        if (result != null) {
            return String.valueOf(result);
        }
        return "<unreadable-spell-id class=" + safeClassName(spell) + ">";
    }

    public static String readSpellIdFromScrollStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return "<empty-stack>";
        }
        try {
            Class<?> containerClass = Class.forName("io.redspace.ironsspellbooks.api.spells.ISpellContainer");
            Method getOrCreate = containerClass.getMethod("getOrCreate", ItemStack.class);
            Object container = getOrCreate.invoke(null, stack);
            if (container == null) {
                return "<null-spell-container>";
            }
            Method getSpellAtIndex = containerClass.getMethod("getSpellAtIndex", int.class);
            Object spellData = getSpellAtIndex.invoke(container, 0);
            if (spellData == null) {
                return "<null-spell-data>";
            }
            Object spell = invokeNoArg(spellData, "getSpell");
            return readSpellId(spell);
        } catch (Throwable t) {
            return "<scroll-spell-reflection-failed: " + t.getClass().getSimpleName() + ": " + sanitize(t.getMessage()) + ">";
        }
    }

    public static String readLevelFromScrollStack(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return "<empty-stack>";
        }
        try {
            Class<?> containerClass = Class.forName("io.redspace.ironsspellbooks.api.spells.ISpellContainer");
            Method getOrCreate = containerClass.getMethod("getOrCreate", ItemStack.class);
            Object container = getOrCreate.invoke(null, stack);
            Method getSpellAtIndex = containerClass.getMethod("getSpellAtIndex", int.class);
            Object spellData = getSpellAtIndex.invoke(container, 0);
            Object level = invokeNoArg(spellData, "getLevel");
            return String.valueOf(level);
        } catch (Throwable t) {
            return "<level-read-failed>";
        }
    }

    public static Object readField(Object object, String fieldName) {
        if (object == null) {
            return null;
        }
        try {
            Field field = object.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(object);
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static void traceSpellObject(String source, Object spellLike, String extra) {
        String cls = safeClassName(spellLike);
        String spellId = readSpellId(spellLike);
        boolean ball = isBallLightningId(spellId) || isBallLightningObject(spellLike);
        if (ball) {
            logInfo("{} BALL-LIGHTNING TRACE spellId={} spellClass={} {}", source, spellId, cls, extra == null ? "" : extra);
            return;
        }
        if (looksLikeIronsObject(spellLike) && genericSpellLogs < 30) {
            genericSpellLogs++;
            logInfo("{} generic Iron's spell trace spellId={} spellClass={} {}", source, spellId, cls, extra == null ? "" : extra);
        }
    }

    public static void traceEntity(String source, Entity entity) {
        if (entity == null) {
            return;
        }
        String cls = safeClassName(entity);
        String type = safeEntityType(entity);
        boolean ball = isBallLightningObject(entity) || isBallLightningId(type);
        if (ball) {
            logInfo("{} BALL-LIGHTNING ENTITY entityClass={} entityType={} levelSide={}", source, cls, type, entity.level().isClientSide() ? "CLIENT" : "SERVER");
            return;
        }
        if (looksLikeIronsEntity(entity) && genericIronEntityLogs < 40) {
            genericIronEntityLogs++;
            logInfo("{} Iron-like entity entityClass={} entityType={} levelSide={}", source, cls, type, entity.level().isClientSide() ? "CLIENT" : "SERVER");
        }
    }

    private static Object invokeNoArg(Object target, String methodName) {
        if (target == null) {
            return null;
        }
        try {
            Method method = target.getClass().getMethod(methodName);
            method.setAccessible(true);
            return method.invoke(target);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String sanitize(String message) {
        if (message == null) {
            return "";
        }
        return message.replace('\n', ' ').replace('\r', ' ');
    }
}
