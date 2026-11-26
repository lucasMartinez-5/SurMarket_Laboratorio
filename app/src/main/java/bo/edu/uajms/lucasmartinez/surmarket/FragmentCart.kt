package bo.edu.uajms.lucasmartinez.surmarket

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import bo.edu.uajms.lucasmartinez.surmarket.models.CartItem
import java.util.Locale

class FragmentCart : Fragment() {

    private lateinit var IMV_FRGCart_Back: ImageView
    private lateinit var LNL_FRGCart_ClearCart: LinearLayout
    private lateinit var RCV_FRGCart_ProductsList: RecyclerView
    private lateinit var TXV_FRGCart_Subtotal: TextView
    private lateinit var TXV_FRGCart_Shipping: TextView
    private lateinit var TXV_FRGCart_Total: TextView
    private lateinit var BTN_FRGCart_Checkout: View

    private lateinit var adapterCart: AdapterCart
    private val listaCartItems = mutableListOf<CartItem>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initializeViews(view)
        configureRecyclerView()
        configureListeners()
        loadSampleCartItems()
    }

    private fun initializeViews(view: View) {
        IMV_FRGCart_Back = view.findViewById(R.id.IMV_FRGCart_Back)
        LNL_FRGCart_ClearCart = view.findViewById(R.id.LNL_FRGCart_ClearCart)
        RCV_FRGCart_ProductsList = view.findViewById(R.id.RCV_FRGCart_ProductsList)
        TXV_FRGCart_Subtotal = view.findViewById(R.id.TXV_FRGCart_Subtotal)
        TXV_FRGCart_Shipping = view.findViewById(R.id.TXV_FRGCart_Shipping)
        TXV_FRGCart_Total = view.findViewById(R.id.TXV_FRGCart_Total)
        BTN_FRGCart_Checkout = view.findViewById(R.id.BTN_FRGCart_Checkout)
    }

    private fun configureRecyclerView() {
        adapterCart = AdapterCart(
            cartItems = listaCartItems,
            onPlusClicked = { item ->
                item.quantity += 1
                adapterCart.notifyDataChanged()
                updateCartTotals()
                Toast.makeText(requireContext(), "MAS", Toast.LENGTH_SHORT).show()
            },
            onMinusClicked = { item ->
                if (item.quantity > 1) {
                    item.quantity -= 1
                    adapterCart.notifyDataChanged()
                    updateCartTotals()
                }
                Toast.makeText(requireContext(), "MENOS", Toast.LENGTH_SHORT).show()
            },
            onDeleteClicked = { item ->
                listaCartItems.remove(item)
                adapterCart.notifyDataChanged()
                updateCartTotals()
                Toast.makeText(
                    requireContext(),
                    "${item.name} eliminado del carrito",
                    Toast.LENGTH_SHORT
                ).show()
            }
        )
        RCV_FRGCart_ProductsList.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = adapterCart
        }
    }

    private fun configureListeners() {
        IMV_FRGCart_Back.setOnClickListener {
            findNavController().popBackStack()
        }

        LNL_FRGCart_ClearCart.setOnClickListener {
            if (listaCartItems.isNotEmpty()) {
                listaCartItems.clear()
                adapterCart.notifyDataChanged()
                updateCartTotals()
                Toast.makeText(
                    requireContext(),
                    "Carrito vaciado",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        BTN_FRGCart_Checkout.setOnClickListener {
            Toast.makeText(requireContext(), "GRACIAS POR SU COMPRA", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadSampleCartItems() {
        val sampleItems = listOf(
            CartItem(
                id = 1,
                name = "Té Verde Mate",
                unitPrice = 4.99,
                quantity = 1,
                category = "Infusiones"
            ),
            CartItem(
                id = 2,
                name = "Fideo",
                unitPrice = 2.50,
                quantity = 2,
                category = "Alimentos"
            ),
            CartItem(
                id = 3,
                name = "Dulce de Leche",
                unitPrice = 3.75,
                quantity = 1,
                category = "Lácteos"
            )
        )
        listaCartItems.clear()
        listaCartItems.addAll(sampleItems)
        adapterCart.notifyDataChanged()
        updateCartTotals()
    }

    private fun updateCartTotals() {
        val subtotal = listaCartItems.sumOf { it.totalPrice }
        val shipping = if (listaCartItems.isNotEmpty()) 0.00 else 0.00
        val total = subtotal + shipping

        TXV_FRGCart_Subtotal.text = String.format(Locale.US, "%.2f Bs.", subtotal)
        TXV_FRGCart_Shipping.text = String.format(Locale.US, "%.2f Bs.", shipping)
        TXV_FRGCart_Total.text = String.format(Locale.US, "%.2f Bs.", total)
    }
}
