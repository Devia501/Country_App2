package com.example.countryapp2

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.countryapp2.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with(binding) {
            val adapterStatus = ArrayAdapter.createFromResource(
                this@MainActivity,
                R.array.presinsi,
                android.R.layout.simple_spinner_item
            )
            adapterStatus.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatus.adapter = adapterStatus

            spinnerStatus.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    val status = parent.getItemAtPosition(position).toString()
                    etKeterangan.visibility =
                        if (status == "Sakit" || status == "Izin") View.VISIBLE else View.GONE
                }

                override fun onNothingSelected(parent: AdapterView<*>) {
                }
            }

            btnSubmit.setOnClickListener {
                val day = datePicker.dayOfMonth
                val month = datePicker.month
                val year = datePicker.year

                val hour = timePicker.hour
                val minute = timePicker.minute

                val status = spinnerStatus.selectedItem.toString()
                val keterangan = etKeterangan.text.toString()

                val calendar = Calendar.getInstance()
                calendar.set(year, month, day, hour, minute)
                val formatter = SimpleDateFormat("d MMMM yyyy 'jam' hh:mm a", Locale("id", "ID"))
                val formattedDate = formatter.format(calendar.time)

                var result = "Presensi berhasil $formattedDate"

                if (status == "Sakit" || status == "Izin") {
                    result += "\nKeterangan: $keterangan"
                }

                Toast.makeText(this@MainActivity, result, Toast.LENGTH_LONG).show()
            }
        }
    }
}
