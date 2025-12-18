package com.example.weatherforecast

import android.os.AsyncTask
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.json.JSONObject
import java.net.URL


class MainActivity : AppCompatActivity() {

    var city: String = "London"
    var api: String = "0000b31fa22300e38ea29ac42a1a9d31"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       //
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        weathertask().execute()
        findViewById<Button>(R.id.btnChangeCity).setOnClickListener(){
            city = findViewById<EditText>(R.id.edittextCity).text.toString()
            weathertask().execute()
        }
    }

    inner class weathertask() : AsyncTask<String, Void, String>(){
        override fun onPreExecute() {
            super.onPreExecute()
            findViewById<RelativeLayout>(R.id.holder).visibility = View.GONE
            findViewById<ProgressBar>(R.id.progressBar).visibility = View.VISIBLE

        }

        override fun doInBackground(vararg params: String?): String? {          //override is used when a child class changes the behavior of a function defined in the parent class or interface.//vararg params: String? → It takes zero or more String inputs (like city names or URLs).,:string? function return data in string
            var response : String?
             try {
               response =  URL("https://api.openweathermap.org/data/2.5/weather?q=$city&units=metric&appid=$api").readText(Charsets.UTF_8)
//readtextUsedToSaveDataFromApiInJsonFormateAndStoreAsString
            } catch (e: Exception) {                                                                    //prevent from crash
               response =  null                                                  //Do the heavy or long-running task like: network
            }
            return response
        }

        override fun onPostExecute(result: String?) {        //Update the UI with the result — show data, hide loading, etc.
           // super.onPostExecute(result)                    //super used to get original emplementation of that method or function  //result is the output from doInBackground() — usually the API response as a String.
            try {
                val jsonObj = JSONObject(result)

                val main = jsonObj.getJSONObject("main")
                val wind = jsonObj.getJSONObject("wind")
                val weather = jsonObj.getJSONArray("weather").getJSONObject(0)     //rainy,cloudy
                val temp = main.getString("temp") + "°C"
                val humidity = main.getString("humidity") + "%"
                val windSpeed = wind.getString("speed") + "km/h"
                val mainMain = weather.getString("main")
                val icon = weather.getString("icon")

                findViewById<TextView>(R.id.city).text = city
                findViewById<TextView>(R.id.temperature).text = temp
                findViewById<TextView>(R.id.humidity).text = humidity
                findViewById<TextView>(R.id.wind).text = windSpeed
                findViewById<TextView>(R.id.textCondition).text = mainMain

                when (icon) {
                    "01d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.sunny)
                    "01n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.moon)
                    "02d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.sun_cloud)
                    "02n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.moon_cloud)
                    "03d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.cloudy)
                    "03n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.cloudy)
                    "04d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.cloudy)
                    "04n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.cloudy)
                    "09d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.rain)
                    "09n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.rain)
                    "10d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.rain)
                    "10n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.rain)
                    "11d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.strom)
                    "11n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.strom)
                    "13d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.snow)
                    "13n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.snow)
                    "50d" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.mist)
                    "50n" -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.mist)
                    else -> findViewById<ImageView>(R.id.imgcondition).setImageResource(R.drawable.sunny)


                }

                findViewById<ProgressBar>(R.id.progressBar).visibility = View.GONE
                findViewById<RelativeLayout>(R.id.holder).visibility = View.VISIBLE


            } catch (e: Exception) {
                findViewById<ProgressBar>(R.id.progressBar).visibility = View.GONE
                findViewById<TextView>(R.id.errortext).visibility = View.VISIBLE
                findViewById<RelativeLayout>(R.id.holder).visibility = View.GONE
            }
        }
    }
}