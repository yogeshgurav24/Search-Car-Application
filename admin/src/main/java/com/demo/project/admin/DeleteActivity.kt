package com.demo.project.admin

import android.app.AlertDialog
import android.app.Dialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.demo.project.admin.databinding.ActivityDeleteBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import java.nio.file.attribute.AclEntry.Builder

class DeleteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeleteBinding
    private lateinit var databaseReference: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDeleteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDelete.setOnClickListener {

            val vehicleNumber = binding.edtDelete.text.toString()

            if(vehicleNumber.isNotEmpty())
            {
                deleteVehicle(vehicleNumber)
            }
            else{
                Toast.makeText(this,"Vehicle Number Is Required!",Toast.LENGTH_SHORT).show()
            }

        }

        binding.backbtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

    }

    private fun deleteVehicle(vehicleNumber: String)
    {
        databaseReference = FirebaseDatabase.getInstance().getReference("Vehicle Information")

        val Builder = AlertDialog.Builder(this)

        Builder.setTitle("Alert!")
        Builder.setMessage("Are You Sure! You Want To Remove Vehicle?")

        Builder.setPositiveButton("Yes"){Dialog,_->
            databaseReference.child(vehicleNumber).get().addOnSuccessListener {

                if(it.exists()) {
                    databaseReference.child(vehicleNumber).removeValue().addOnSuccessListener {

                        binding.edtDelete.setText("")
                        Toast.makeText(this, "Vehicle Information Deleted Successfully", Toast.LENGTH_SHORT).show()

                    }.addOnFailureListener {
                        Toast.makeText(this, "Something Went Wrong!", Toast.LENGTH_SHORT).show()

                    }
                }
                else{
                    Toast.makeText(this,"Vehicle Number Not Found! Enter Valid Number",Toast.LENGTH_SHORT).show()
                }

            }.addOnFailureListener {
                    Toast.makeText(this,"Invalid Number!",Toast.LENGTH_SHORT).show()
            }

            Dialog.dismiss()
        }

        Builder.setNegativeButton("No"){Dialog,_ ->

            Dialog.dismiss()
        }

        val dialog = Builder.create()
        dialog.show()

    }
}