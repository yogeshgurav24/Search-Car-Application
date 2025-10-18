package com.demo.project.admin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.widget.Toast
import com.demo.project.admin.databinding.ActivityUpdateBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class Update_Activity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateBinding
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSearch.setOnClickListener {

            val VehicleNumber = binding.vehicleNumber.text.toString()

            if(VehicleNumber.isNotEmpty())
            {
                 search_upt(VehicleNumber)
            }
            else{
                Toast.makeText(this,"Enter Vehicle Number Like (GJ-05-Z-1234) Format",Toast.LENGTH_LONG).show()
            }

        }

        binding.update.setOnClickListener {
            val vehicleData = binding.vehicleNumber.text.toString()

            if(vehicleData.isNotEmpty())
            {
                updateVehicle(vehicleData)
            }
            else
            {
                Toast.makeText(this,"Vehicle Number is Required! ",Toast.LENGTH_LONG).show()
            }
        }

        binding.backbtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }

    private fun search_upt(VehicleNumber: String)
    {
        databaseReference = FirebaseDatabase.getInstance().getReference("Vehicle Information")
        databaseReference.child(VehicleNumber).get().addOnSuccessListener {

            if(it.exists())
            {
                val ownerName = it.child("ownerName").value.toString()
                val brandName = it.child("vehicleBrand").value.toString()
                val vehicleRTO = it.child("vehicleRTO").value.toString()

                Toast.makeText(this,"Vehicle Information Is Found",Toast.LENGTH_SHORT).show()

//                binding.edtSearch.text.clear()

                binding.owner.setText(ownerName)
                binding.brand.setText(brandName)
                binding.vehicleRTO.setText(vehicleRTO)
            }
            else{
                Toast.makeText(this,"Number Is Not Exists!",Toast.LENGTH_SHORT).show()
                binding.owner.setText("")
                binding.brand.setText("")
                binding.vehicleRTO.setText("")
            }
        }.addOnFailureListener {
            Toast.makeText(this,"Failed To Find Vehicle Information!",Toast.LENGTH_SHORT).show()
        }

    }



    private fun updateVehicle(VehicleNumber: String)
    {
        val ownername = binding.owner.text.toString()
        val brand = binding.brand.text.toString()
        val rto = binding.vehicleRTO.text.toString()

        val vehicledt = mapOf<String, String>("ownerName" to ownername, "vehicleBrand" to brand, "vehicleRTO" to rto)

        databaseReference = FirebaseDatabase.getInstance().getReference("Vehicle Information")

        databaseReference.child(VehicleNumber).get().addOnSuccessListener {

            if(it.exists()) {
                if(ownername.isNotEmpty() && brand.isNotEmpty() && rto.isNotEmpty()) {
                    databaseReference.child(VehicleNumber).updateChildren(vehicledt)
                        .addOnSuccessListener {

                            Toast.makeText(
                                this,
                                "Vehicle Information Updated Successfully",
                                Toast.LENGTH_SHORT
                            ).show()
                            binding.owner.setText("")
                            binding.brand.setText("")
                            binding.vehicleRTO.setText("")
                        }.addOnFailureListener {
                            Toast.makeText(
                                this,
                                "Something Went Wrong! Try Again",
                                Toast.LENGTH_SHORT
                            ).show()

                        }
                }
                else{
                    Toast.makeText(this,"Vehicle Data Not Found! Please Click On Search Button",Toast.LENGTH_LONG).show()
                }

            }else{
                Toast.makeText(this,"Vehicle Number Is Not Exists! Please Enter Valid Number",Toast.LENGTH_LONG).show()
                binding.owner.setText("")
                binding.brand.setText("")
                binding.vehicleRTO.setText("")
            }

        }.addOnFailureListener {
            Toast.makeText(this,"Something Went Wrong! Please Verify Information",Toast.LENGTH_LONG).show()
        }

    }

}