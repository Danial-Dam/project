
package com.example.panapet.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.panapet.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _b: FragmentSettingsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentSettingsBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val prefs = requireContext()
            .getSharedPreferences("settings", Context.MODE_PRIVATE)

        b.switchDark.isChecked =
            prefs.getBoolean("dark_mode", false)

        b.switchDark.setOnCheckedChangeListener { _, checked ->

            prefs.edit()
                .putBoolean("dark_mode", checked)
                .apply()

            AppCompatDelegate.setDefaultNightMode(
                if (checked) {
                    AppCompatDelegate.MODE_NIGHT_YES
                } else {
                    AppCompatDelegate.MODE_NIGHT_NO
                }
            )
        }

        b.aboutButton.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("🐾 PanaPet туралы")
                .setMessage(
                    "PanaPet — үй жануарларына жаңа үй табуға арналған қосымша.\n\n" +
                            "Мұнда жануарларды көруге, таңдаулыларға қосуға және " +
                            "үй жануарын асырап алуға байланысты ақпаратпен танысуға болады.\n\n" +
                            "Әр жануарға бақытты үй табылсын! ❤️"
                )
                .setPositiveButton("Жақсы", null)
                .show()
        }

        b.shareButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(
                    Intent.EXTRA_TEXT,
                    "PanaPet — жануарларға жаңа үй табуға арналған қосымша! 🐾"
                )
            }

            startActivity(
                Intent.createChooser(intent, "PanaPet қосымшасымен бөлісу")
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
