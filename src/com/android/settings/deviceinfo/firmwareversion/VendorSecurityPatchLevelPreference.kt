/*
 * SPDX-FileCopyrightText: 2019-2025 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.settings.deviceinfo.firmwareversion

import android.content.Context
import android.os.SystemProperties
import android.text.format.DateFormat
import androidx.preference.Preference
import com.android.settings.R
import com.android.settingslib.metadata.PreferenceMetadata
import com.android.settingslib.metadata.PreferenceSummaryProvider
import com.android.settingslib.preference.PreferenceBinding
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale

class VendorSecurityPatchLevelPreference :
    PreferenceMetadata, PreferenceSummaryProvider, PreferenceBinding {

    override val key: String
        get() = "vendor_security_key"

    override val purpose: Int
        get() = R.string.security_key_purpose

    override val title: Int
        get() = R.string.vendor_security_patch

    override fun bind(preference: Preference, metadata: PreferenceMetadata) {
        super.bind(preference, metadata)
        preference.isSelectable = false
        preference.isCopyingEnabled = true
    }

    override fun getSummary(context: Context): CharSequence {
        val patchLevel = SystemProperties.get(VENDOR_SECURITY_PATCH_PROPERTY)
        if (patchLevel.isEmpty()) return context.getString(R.string.unknown)

        return try {
            val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(patchLevel)
            val format = DateFormat.getBestDateTimePattern(Locale.getDefault(), "dMMMMyyyy")
            DateFormat.format(format, date).toString()
        } catch (_: ParseException) {
            patchLevel
        }
    }

    companion object {
        private const val VENDOR_SECURITY_PATCH_PROPERTY = "ro.vendor.build.security_patch"
    }
}
