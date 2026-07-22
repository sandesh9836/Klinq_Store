package com.example.klinqstore.ui.product

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.example.klinqstore.R
import com.example.klinqstore.data.model.ProductColor
import com.example.klinqstore.databinding.ActivityProductBinding
import com.example.klinqstore.ui.adapter.BannerAdapter
import com.example.klinqstore.ui.adapter.ColorAdapter

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    private lateinit var bannerAdapter: BannerAdapter
    private lateinit var colorAdapter: ColorAdapter

    private var quantity = 1
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityProductBinding.inflate(layoutInflater)

        setContentView(binding.root)

        updateQuantityUI()

        observeData()

        viewModel.loadProduct()

        binding.btnPlus.setOnClickListener {
            quantity++
            updateQuantityUI()
        }

        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateQuantityUI()
            }
        }

        binding.ivBack.setOnClickListener {
            finish()
        }

        binding.btnShare.setOnClickListener {

            val intent = Intent(Intent.ACTION_SEND)

            intent.type = "text/plain"

            val product = viewModel.productLiveData.value?.data

            intent.putExtra(
                Intent.EXTRA_TEXT,
                "${product?.name}\nPrice: ${product?.final_price} KWD"
            )

            startActivity(Intent.createChooser(intent, "Share"))

        }

        var favourite = false

        binding.ivWishlist.setOnClickListener {

            favourite = !favourite

            if (favourite) {
                binding.ivWishlist.setImageResource(R.drawable.heart)
                binding.ivWishlist.setColorFilter(
                    getColor(android.R.color.holo_red_dark)
                )
            } else {
                binding.ivWishlist.setImageResource(R.drawable.outline_heart)
                binding.ivWishlist.clearColorFilter()
            }
        }

        binding.btnAddBag.setOnClickListener {

            Toast.makeText(
                this,
                "Added To Bag",
                Toast.LENGTH_SHORT
            ).show()

        }

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                setCurrentIndicator(position)
            }
        })

    }

    private fun updateQuantityUI() {
        binding.tvQuantity.text = quantity.toString()
        binding.btnMinus.isClickable = quantity > 1
        binding.btnMinus.alpha = if (quantity > 1) 1f else 0.4f
    }

    private fun setupIndicator(size:Int){

        binding.layoutDots.removeAllViews()

        repeat(size){

            val dot= ImageView(this)

            dot.setImageResource(R.drawable.dot_unselected)

            val params= LinearLayout.LayoutParams(38,38)

            params.setMargins(8,0,8,0)

            binding.layoutDots.addView(dot,params)

        }

    }

    private fun setCurrentIndicator(position: Int) {

        val childCount = binding.layoutDots.childCount

        for (i in 0 until childCount) {

            val imageView = binding.layoutDots.getChildAt(i) as ImageView

            if (i == position) {
                imageView.setImageResource(R.drawable.dot_selected)
            } else {
                imageView.setImageResource(R.drawable.dot_unselected)
            }
        }
    }

    private fun setupBanner(images: List<String>) {
        bannerAdapter = BannerAdapter(images)
        binding.viewPager.adapter = bannerAdapter

        setupIndicator(images.size)
        setCurrentIndicator(0)
    }

    private fun setupColors(colors: List<ProductColor>) {

        colorAdapter = ColorAdapter(colors) { color ->

            bannerAdapter = BannerAdapter(color.images)
            binding.viewPager.adapter = bannerAdapter

            setupIndicator(color.images.size)
            setCurrentIndicator(0)

            binding.viewPager.setCurrentItem(0, false)
        }

        binding.rvColors.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        binding.rvColors.adapter = colorAdapter
    }

    private fun observeData() {

        viewModel.productLiveData.observe(this) { response ->

            val product = response.data

            binding.tvProductName.text = product.name

            binding.tvHeadProductName.text = product.name

            binding.tvBrand.text = product.brand_name

            binding.tvPrice.text = "${"%.2f".format(product.final_price.toDouble())} KWD"

            binding.tvSku.text = "SKU : ${product.sku}"

            binding.tvDescription.text =
                HtmlCompat.fromHtml(
                    product.description,
                    HtmlCompat.FROM_HTML_MODE_LEGACY
                )

            setupBanner(product.images)

            setupColors(product.configurable_option.first().attributes)

        }

    }

}