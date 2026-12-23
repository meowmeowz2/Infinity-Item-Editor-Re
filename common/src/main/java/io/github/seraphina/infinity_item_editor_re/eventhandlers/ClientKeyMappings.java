package io.github.seraphina.infinity_item_editor_re.eventhandlers;

import io.github.seraphina.infinity_item_editor_re.ModSource;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import com.mojang.blaze3d.platform.InputConstants;

/*
 * This class is the central list of keyboard shortcuts used by the client.
 *
 * A key mapping is just a description of a shortcut. The code that reacts
 * to a shortcut lives elsewhere, which keeps registration and behavior
 * from becoming tangled together.
 *
 * The category identifier groups these shortcuts in the Controls screen.
 * Keeping the category under this mod's namespace helps avoid collisions
 * with categories supplied by Minecraft or other mods.
 *
 * The comments in this file are intentionally more detailed than necessary.
 * They are documentation only and do not change how any shortcut behaves.
 */
public final class ClientKeyMappings {

    /*
     * Shared category for this mod's client-side key mappings.
     * The identifier is built from the mod namespace and the "main" path.
     */
    public static final KeyMapping.Category CATEGORY = new KeyMapping.Category(
            Identifier.fromNamespaceAndPath(ModSource.MODID, "main")
    );

    /*
     * Opens the editor interface.
     *
     * The translation key is resolved from the language resources.
     * The default key is U, while the category above controls where
     * the mapping appears in the in-game Controls menu.
     */
    public static final KeyMapping OPEN_EDITOR = new KeyMapping(
            "key." + ModSource.MODID + ".open_editor",
            InputConstants.KEY_U,
            CATEGORY
    );

    /*
     * Copies the currently selected target.
     *
     * This declaration does not perform the copy itself; it only defines
     * the key mapping that the client event handler listens for.
     */
    public static final KeyMapping COPY_TARGET = new KeyMapping(
            "key." + ModSource.MODID + ".copy_target",
            InputConstants.KEY_V,
            CATEGORY
    );

    /*
     * Saves the current realm.
     *
     * The G key is the default binding. Players can change it through
     * the normal Minecraft Controls screen if they prefer another key.
     */
    public static final KeyMapping SAVE_REALM = new KeyMapping(
            "key." + ModSource.MODID + ".save_realm",
            InputConstants.KEY_G,
            CATEGORY
    );

    /*
     * Removes the hovered item from the Void storage tab.
     *
     * This mapping is separate from the refresh mapping below so that
     * removing an entry and rebuilding the visible tab remain distinct
     * user actions. The default binding is H.
     */
    public static final KeyMapping REMOVE_VOID_ITEM = new KeyMapping(
            "key." + ModSource.MODID + ".remove_void_item",
            InputConstants.KEY_H,
            CATEGORY
    );

    /*
     * Refreshes the contents displayed by the Void tab.
     *
     * Refreshing is intentionally a separate shortcut from removal:
     * it allows the visible tab to be rebuilt without requesting that
     * any stored item be deleted. The default binding is R.
     */
    public static final KeyMapping REFRESH_VOID_TAB = new KeyMapping(
            "key." + ModSource.MODID + ".refresh_void_tab",
            InputConstants.KEY_R,
            CATEGORY
    );

    /*
     * Prevents this utility class from being instantiated.
     *
     * All members are static because key mappings are shared client
     * configuration objects rather than per-instance state.
     */
    private ClientKeyMappings() {
    }
}
