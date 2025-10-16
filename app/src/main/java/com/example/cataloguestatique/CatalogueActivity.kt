package com.example.cataloguestatique

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
class CatalogueActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalogue)
        val btn1 = findViewById<Button>(R.id.btnProduit1)
        val btn2 = findViewById<Button>(R.id.btnProduit2)
        val btn3 = findViewById<Button>(R.id.btnProduit3)
        val btn4 = findViewById<Button>(R.id.btnProduit4)
        val btn5 = findViewById<Button>(R.id.btnProduit5)
        btn1.setOnClickListener {
            Toast.makeText(this, "Produit 1 ajouté au panier ✅",
                Toast.LENGTH_SHORT).show()
        }
        }}