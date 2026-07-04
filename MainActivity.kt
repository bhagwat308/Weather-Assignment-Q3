package com.example.weatherassignment

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.weatherassignment.api.ApiClient
import com.example.weatherassignment.model.WeatherResponse
import com.example.weatherassignment.utils.Constants
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var etCity: EditText
    private lateinit var btnSearch: Button
    private lateinit var progressBar: ProgressBar

    private lateinit var imgWeather: ImageView

    private lateinit var tvCity: TextView
    private lateinit var tvTemp: TextView
    private lateinit var tvWeather: TextView
    private lateinit var tvHumidity: TextView
    private lateinit var tvPressure: TextView
    private lateinit var tvWind: TextView
    private lateinit var tvSunrise: TextView
    private lateinit var tvSunset: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etCity = findViewById(R.id.etCity)
        btnSearch = findViewById(R.id.btnSearch)
        progressBar = findViewById(R.id.progressBar)

        imgWeather = findViewById(R.id.imgWeather)

        tvCity = findViewById(R.id.tvCity)
        tvTemp = findViewById(R.id.tvTemp)
        tvWeather = findViewById(R.id.tvWeather)
        tvHumidity = findViewById(R.id.tvHumidity)
        tvPressure = findViewById(R.id.tvPressure)
        tvWind = findViewById(R.id.tvWind)
        tvSunrise = findViewById(R.id.tvSunrise)
        tvSunset = findViewById(R.id.tvSunset)

        btnSearch.setOnClickListener {

            val city = etCity.text.toString().trim()

            if (city.isEmpty()) {
                Toast.makeText(this, "Enter City Name", Toast.LENGTH_SHORT).show()
            } else {
                getWeather(city)
            }
        }
    }

    private fun getWeather(city: String) {

        progressBar.visibility = View.VISIBLE

        ApiClient.api.getWeather(
            city,
            Constants.API_KEY,
            "metric"
        ).enqueue(object : Callback<WeatherResponse> {

            override fun onResponse(
                call: Call<WeatherResponse>,
                response: Response<WeatherResponse>
            ) {

                progressBar.visibility = View.GONE

                if (response.isSuccessful && response.body() != null) {

                    val data = response.body()!!

                    tvCity.text = data.name

                    tvTemp.text = "${data.main.temp} °C"

                    tvWeather.text = data.weather[0].description

                    tvHumidity.text =
                        "Humidity : ${data.main.humidity}%"

                    tvPressure.text =
                        "Pressure : ${data.main.pressure} hPa"

                    tvWind.text =
                        "Wind Speed : ${data.wind.speed} m/s"

                    tvSunrise.text =
                        "Sunrise : ${
                            convertTime(data.sys.sunrise)
                        }"

                    tvSunset.text =
                        "Sunset : ${
                            convertTime(data.sys.sunset)
                        }"

                    val icon =
                        "https://openweathermap.org/img/wn/${data.weather[0].icon}@4x.png"

                    Glide.with(this@MainActivity)
                        .load(icon)
                        .into(imgWeather)

                } else {

                    Toast.makeText(
                        this@MainActivity,
                        "City Not Found",
                        Toast.LENGTH_LONG
                    ).show()

                }

            }

            override fun onFailure(
                call: Call<WeatherResponse>,
                t: Throwable
            ) {

                progressBar.visibility = View.GONE

                Toast.makeText(
                    this@MainActivity,
                    t.message,
                    Toast.LENGTH_LONG
                ).show()

            }

        })

    }

    private fun convertTime(time: Long): String {

        val date = Date(time * 1000)

        val format = SimpleDateFormat(
            "hh:mm a",
            Locale.getDefault()
        )

        return format.format(date)

    }

}