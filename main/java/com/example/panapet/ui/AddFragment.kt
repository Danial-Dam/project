
package com.example.panapet.ui

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import coil.load
import com.example.panapet.data.AppDatabase
import com.example.panapet.data.Pet
import com.example.panapet.databinding.FragmentAddBinding
import com.example.panapet.util.Validator
import kotlinx.coroutines.launch

class AddFragment : Fragment() {

    private var _b: FragmentAddBinding? = null
    private val b get() = _b!!

    private var selectedPhotoUri: String = ""

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedPhotoUri = it.toString()
                b.selectedImage.load(it)
            }
        }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _b = FragmentAddBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        b.choosePhotoButton.setOnClickListener {
            imagePicker.launch("image/*")
        }

        b.saveButton.setOnClickListener {
            save()
        }
    }

    private fun save() {
        val name = b.inputName.text.toString().trim()
        val type = b.inputType.text.toString().trim()
        val ageStr = b.inputAge.text.toString().trim()
        val city = b.inputCity.text.toString().trim()
        val phone = b.inputPhone.text.toString().trim()
        val email = b.inputEmail.text.toString().trim()
        val desc = b.inputDesc.text.toString().trim()
        val owner = b.inputOwner.text.toString().trim()

        if (!Validator.isNotBlank(name)) {
            toast("Аты бос!")
            return
        }

        if (!Validator.isNotBlank(type)) {
            toast("Түрі бос!")
            return
        }

        if (!Validator.isValidAge(ageStr)) {
            toast("Жас қате!")
            return
        }

        if (!Validator.isNotBlank(city)) {
            toast("Қала бос!")
            return
        }

        if (!Validator.isValidPhone(phone)) {
            toast("Телефон қате!")
            return
        }

        if (!Validator.isValidEmail(email)) {
            toast("Email қате!")
            return
        }

        val pet = Pet(
            name = name,
            type = type,
            age = ageStr.toInt(),
            gender = "Белгісіз",
            city = city,
            description = desc,
            vaccinated = false,
            photoUri = selectedPhotoUri,
            ownerName = owner,
            phone = phone,
            email = email
        )

        viewLifecycleOwner.lifecycleScope.launch {
            AppDatabase.getInstance(requireContext())
                .petDao()
                .insert(pet)

            toast("Жануар сәтті сақталды!")

            b.inputName.text?.clear()
            b.inputType.text?.clear()
            b.inputAge.text?.clear()
            b.inputCity.text?.clear()
            b.inputPhone.text?.clear()
            b.inputEmail.text?.clear()
            b.inputDesc.text?.clear()
            b.inputOwner.text?.clear()

            selectedPhotoUri = ""
            b.selectedImage.setImageURI(null)
        }
    }

    private fun toast(message: String) {
        Toast.makeText(
            requireContext(),
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}
