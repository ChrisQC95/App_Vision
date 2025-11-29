package com.example.mykhuella

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.ByteArrayOutputStream
import android.widget.Toast
import android.content.Intent
import android.app.Activity
import androidx.activity.result.ActivityResultLauncher
import android.provider.MediaStore
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import com.example.mykhuella.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var mBitmap = Bitmap.createBitmap(512,512, Bitmap.Config.ARGB_8888)
    private var uri: Uri? = null
    private lateinit var photoDir: Uri

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        fun uploadImage(bitmap: Bitmap) {
            val byteArrayOutputStream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream)
            val byteArray = byteArrayOutputStream.toByteArray()
            val requestBody = RequestBody.create("image/*".toMediaTypeOrNull(), byteArray)
            val body = MultipartBody.Part.createFormData("file", "image.jpeg", requestBody)

            val call = RetrofitHuella.instance.predict(body)
            call.enqueue(object : Callback<ResponseData> {
                override fun onResponse(call: Call<ResponseData>, response: Response<ResponseData>) {
                    if (response.isSuccessful) {
                        val respuesta: String = response.body()?.prediction.toString()
                        binding.lblrespuesta.text = respuesta
                    } else {
                        Toast.makeText(this@MainActivity, "Error 1: en HF"+response.message(), Toast.LENGTH_SHORT).show()
                    }
                }
                override fun onFailure(call: Call<ResponseData>, t: Throwable) {
                    Toast.makeText(this@MainActivity, "Error 2: En movil: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
        val galleryLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK && result.data != null) {
                val selectedImage: Uri? = result.data?.data
                selectedImage?.let {
                    val bitmap = MediaStore.Images.Media.getBitmap(contentResolver, it)
                    mBitmap = bitmap
                    binding.imgHuella.setImageBitmap(bitmap)
                }
            }
        }
        binding.btncargar.setOnClickListener {
            binding.lblrespuesta.setText("")
            val galleryIntent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            galleryLauncher.launch(galleryIntent)
        }
        binding.btnenviar.setOnClickListener(object : View.OnClickListener{
            override fun onClick(v: View?) {
                binding.lblrespuesta.text = "Esperando respuesta "
                Toast.makeText(applicationContext, "Iniciando el proceso...", Toast.LENGTH_LONG).show()
                uploadImage(mBitmap)//
            }
        })
    /* enableEdgeToEdge()

 setntentView(R.layout.activity_main)
 ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
     val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
     v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
     insets
 }*/
}
}