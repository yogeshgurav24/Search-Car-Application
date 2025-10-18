package com.demo.project.searchcar

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.core.text.set
import com.demo.project.searchcar.databinding.ActivityMainBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    private lateinit var Binding: ActivityMainBinding
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(Binding.root)

        Binding.btnSearch.setOnClickListener {

            val VehicleNumber: String = Binding.edtSearch.text.toString()

            if (VehicleNumber.isNotEmpty())
            {
                SearchVehicle(VehicleNumber)
            }
            else{
                Toast.makeText(this,"Enter Vehicle Number...",Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun SearchVehicle(VehicleNumber: String)
    {
        databaseReference = FirebaseDatabase.getInstance().getReference("Vehicle Information")
        databaseReference.child(VehicleNumber).get().addOnSuccessListener {

            if(it.exists())
            {
                val ownerName = it.child("ownerName").value
                val brandName = it.child("vehicleBrand").value
                val vehicleRTO = it.child("vehicleRTO").value
                Toast.makeText(this,"Vehicle Information Is Found",Toast.LENGTH_SHORT).show()

                Binding.edtSearch.text.clear()

                Binding.owner.text = ownerName.toString()
                Binding.brand.text = brandName.toString()
                Binding.vehicleRTO.text = vehicleRTO.toString()
            }
            else{
                Toast.makeText(this,"Vehicle Number Is Not Found!",Toast.LENGTH_LONG).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this,"Something Went Wrong! Try Again",Toast.LENGTH_SHORT).show()

        }
    }
}