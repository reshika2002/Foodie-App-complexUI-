package com.example.foododeringapp

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.SearchView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.tabs.TabLayout
import java.util.Locale


data class FoodItem(val name: String, val imageRes: Int, val category: String)

class MainActivity : AppCompatActivity() {


    private val allFoods = listOf(
        FoodItem("Avocado Juice", R.drawable.avacado, "Drinks"),
        FoodItem("Faluda", R.drawable.faluda, "Drinks"),
        FoodItem("Kiwi Juice", R.drawable.kiwi, "Drinks"),
        FoodItem("Strawberry Juice", R.drawable.satawberry, "Drinks"),

        FoodItem("Cheese Burger", R.drawable.burger, "Junk Food"),
        FoodItem("Potato Chips", R.drawable.chips, "Junk Food"),
        FoodItem("KFC Chicken", R.drawable.kfc, "Junk Food"),
        FoodItem("Pizza", R.drawable.pizza, "Junk Food"),

        FoodItem("Roti", R.drawable.roti, "Traditional"),
        FoodItem("Idli", R.drawable.itly, "Traditional"),
        FoodItem("Noodles", R.drawable.ndles, "Traditional")
    )

    private var currentCategory = "All"
    private var currentSearchQuery = ""
    private lateinit var adapter: FoodAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val recyclerView = findViewById<RecyclerView>(R.id.foodRecyclerView)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        val searchView = findViewById<SearchView>(R.id.searchView)


        val titleLayout = findViewById<View>(R.id.titleLayout)
        val slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left)
        titleLayout.startAnimation(slideInLeft)

        recyclerView.layoutManager = GridLayoutManager(this, 2)


        adapter = FoodAdapter(allFoods)
        recyclerView.adapter = adapter


        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                currentCategory = tab?.text.toString()
                filterFoodList()
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })


        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                currentSearchQuery = newText.orEmpty()
                filterFoodList()
                return true
            }
        })


        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_profile -> {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
                    true
                }
                else -> false
            }
        }
    }


    private fun filterFoodList() {
        val filteredList = allFoods.filter { food ->
            val matchesCategory = currentCategory == "All" || food.category == currentCategory
            val matchesSearch = food.name.lowercase(Locale.ROOT).contains(currentSearchQuery.lowercase(Locale.ROOT))
            matchesCategory && matchesSearch
        }
        adapter.updateList(filteredList)
    }
}


class FoodAdapter(private var foodList: List<FoodItem>) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.food, parent, false)
        return FoodViewHolder(view)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = foodList[position]
        holder.tvName.text = food.name
        holder.imgFood.setImageResource(food.imageRes)
    }

    override fun getItemCount(): Int = foodList.size

    class FoodViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgFood: ImageView = itemView.findViewById(R.id.item_food)
        val tvName: TextView = itemView.findViewById(R.id.FoodName)
    }

    fun updateList(newList: List<FoodItem>) {
        foodList = newList
        notifyDataSetChanged()
    }
}