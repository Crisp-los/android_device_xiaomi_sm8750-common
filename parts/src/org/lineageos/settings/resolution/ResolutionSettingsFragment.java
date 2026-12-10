/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.resolution;

import android.os.Bundle;
import android.widget.Toast;
import androidx.preference.ListPreference;
import com.android.settingslib.widget.SettingsBasePreferenceFragment;
import org.lineageos.settings.R;

public class ResolutionSettingsFragment extends SettingsBasePreferenceFragment {
    private ListPreference mResolution;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.resolution_settings, rootKey);
        mResolution = findPreference("display_resolution");
        mResolution.setOnPreferenceChangeListener((preference, newValue) -> {
            if (!ResolutionUtils.setResolution((String) newValue)) {
                Toast.makeText(requireContext(), R.string.resolution_error, Toast.LENGTH_LONG).show();
                return false;
            }
            return true;
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        mResolution.setValue(ResolutionUtils.getResolution());
    }
}
