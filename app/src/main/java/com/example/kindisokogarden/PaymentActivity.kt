package com.example.kindisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //extract/retrieve/recieve that passed product data from the intent
        val name= intent.getStringExtra("product_name")
        val cost= intent.getIntExtra("product_cost",0)
        val imgname=intent.getStringExtra("product_photo")
        val url = imgname?.replace(" ", "%20")
        val imageUrl="https://kindi.alwaysdata.net/static/images/${url}"

        //finding views textviews
        val txtName=findViewById<TextView>(R.id.txt_product_name)
        val txtCost=findViewById<TextView>(R.id.txt_product_cost)
        val txtDesc=findViewById<TextView>(R.id.txt_product_description)
        val imgProduct=findViewById<ImageView>(R.id.txt_product_photo)


        //update views with data
        txtName.text=name
        txtCost.text="Ksh $cost"
        txtDesc.text= intent.getStringExtra("product_description")

        //Load image using Glide, Load Faster with Glide
        Glide.with(applicationContext)
            .load(imageUrl )
            .placeholder(R.drawable.ic_launcher_background) // Make sure you have a placeholder image
            .into(imgProduct)

        val editPhone=findViewById<EditText>(R.id.edt_phone)
        val payBtn=findViewById<Button>(R.id.pay)
        //set click listener
        payBtn.setOnClickListener {
            val api="https://kindi.alwaysdata.net/api/make_payment"
            val phone=editPhone.text.toString().trim()
            val data= RequestParams()
            data.put("phone_number",phone)
            data.put("amount",cost)
            val helper=ApiHelper(applicationContext)
            helper.post(api,data)

        }

    }
}