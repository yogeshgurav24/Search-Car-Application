package com.demo.project.admin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.demo.project.admin.databinding.ActivityUploadBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Upload_Activity : AppCompatActivity() {

    private lateinit var binding: ActivityUploadBinding
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUploadBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backbtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


        binding.save.setOnClickListener {

            val ownerName = binding.ownername.text.toString()
            val vehicleBrand = binding.vehiclebrand.text.toString()
            val vehicleRTO = binding.vehiclerto.text.toString()
            val vehicleNumber = binding.vehiclenumber.text.toString()

            databaseReference = FirebaseDatabase.getInstance().getReference("Vehicle Information")

            val vehicleData = VehicleData(ownerName,vehicleBrand,vehicleRTO, vehicleNumber)

            databaseReference.child(vehicleNumber).setValue(vehicleData).addOnSuccessListener {
                binding.ownername.text.clear()
                binding.vehiclebrand.text.clear()
                binding.vehiclerto.text.clear()
                binding.vehiclenumber.text.clear()

                Toast.makeText(this,"Vehicle Data Successfully Added!",Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this,"Error! Information Can't Uploaded!",Toast.LENGTH_SHORT).show()
            }

        }
    }
}
