package com.kazesu.manager.ui.screen.extensions

import androidx.annotation.StringRes
import com.kazesu.manager.R
import com.kazesu.manager.ui.util.ExtensionId
import com.kazesu.manager.ui.util.ExtensionState


internal enum class ExtensionPill(@StringRes val labelRes: Int) {
    Unsupported(R.string.extension_status_unsupported_short),
    NotLoaded(R.string.extension_status_not_loaded),
    Forced(R.string.extension_status_forced),
    Managed(R.string.extension_status_managed),
    Enabled(R.string.config_status_applied),
    Disabled(R.string.extension_status_disabled),
    Supported(R.string.extension_status_supported),
}

internal fun pillFor(state: ExtensionState): ExtensionPill = when {
    /*
     * SuSFS is a loadable module, not a compile-time feature: kernelsu.ko
     * always registers the handler, and ksud only demotes the row to
     * "unsupported" because the SUSFS ABI does not answer yet. Report the
     * state the user can act on instead of implying the kernel cannot do it.
     */
    !state.supported && ExtensionId.fromWireName(state.wireName) == ExtensionId.SuSFS ->
        ExtensionPill.NotLoaded
    !state.supported -> ExtensionPill.Unsupported
    state.forced -> ExtensionPill.Forced
    state.managed -> ExtensionPill.Managed
    !state.sticky -> ExtensionPill.Supported
    state.value != 0L -> ExtensionPill.Enabled
    else -> ExtensionPill.Disabled
}
