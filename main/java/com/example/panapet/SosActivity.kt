
package com.example.panapet

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.panapet.databinding.ActivitySosBinding

class SosActivity : AppCompatActivity() {

    private lateinit var b: ActivitySosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        b = ActivitySosBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnBack.setOnClickListener {
            finish()
        }

        b.btnCallVet.setOnClickListener {
            val phone = b.inputPhone.text.toString().trim()

            if (phone.isBlank()) {
                Toast.makeText(this, "Телефон нөмірін енгіз!", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
            }
        }

        b.btnSendMsg.setOnClickListener {
            val address = b.inputAddress.text.toString().trim()
            val description = b.inputDesc.text.toString().trim()
            val phone = b.inputPhone.text.toString().trim()

            if (address.isBlank() || description.isBlank()) {
                Toast.makeText(this, "Мекенжай мен мәліметтерді толтыр!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val message = """
                🆘 PanaPet көмек хабарламасы
                
                📍 Мекенжай: $address
                
                🐾 Жануар туралы: $description
                
                📞 Байланыс: $phone
                
                Көмектесіп жіберіңіз!
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, message)
            }

            startActivity(Intent.createChooser(intent, "Хабарламаны жіберу"))
        }

        b.btnMapVet.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=ветеринарная клиника")
            )
            startActivity(intent)
        }
    }
}
