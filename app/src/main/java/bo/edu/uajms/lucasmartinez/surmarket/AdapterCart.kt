package bo.edu.uajms.lucasmartinez.surmarket

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import bo.edu.uajms.lucasmartinez.surmarket.models.CartItem
import java.util.Locale

class AdapterCart(
    private val cartItems: MutableList<CartItem>,
    private val onPlusClicked: (CartItem) -> Unit,
    private val onMinusClicked: (CartItem) -> Unit,
    private val onDeleteClicked: (CartItem) -> Unit
) : RecyclerView.Adapter<AdapterCart.ViewHolderCart>() {

    class ViewHolderCart(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val IMV_ITCart_ProductImage: ImageView = itemView.findViewById(R.id.IMV_ITCart_ProductImage)
        val TXV_ITCart_ProductName: TextView = itemView.findViewById(R.id.TXV_ITCart_ProductName)
        val TXV_ITCart_UnitPrice: TextView = itemView.findViewById(R.id.TXV_ITCart_UnitPrice)
        val TXV_ITCart_TotalPrice: TextView = itemView.findViewById(R.id.TXV_ITCart_TotalPrice)
        val IMV_ITCart_Delete: ImageView = itemView.findViewById(R.id.IMV_ITCart_Delete)
        val IMV_ITCart_Minus: ImageView = itemView.findViewById(R.id.IMV_ITCart_Minus)
        val TXV_ITCart_Quantity: TextView = itemView.findViewById(R.id.TXV_ITCart_Quantity)
        val IMV_ITCart_Plus: ImageView = itemView.findViewById(R.id.IMV_ITCart_Plus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderCart {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return ViewHolderCart(view)
    }

    override fun onBindViewHolder(holder: ViewHolderCart, position: Int) {
        val item = cartItems[position]
        holder.TXV_ITCart_ProductName.text = item.name
        holder.TXV_ITCart_UnitPrice.text = String.format(Locale.US, "Precio: %.2f Bs.", item.unitPrice)
        holder.TXV_ITCart_TotalPrice.text = String.format(Locale.US, "%.2f Bs.", item.totalPrice)
        holder.TXV_ITCart_Quantity.text = item.quantity.toString()

        if (item.imageResId != 0) {
            holder.IMV_ITCart_ProductImage.setImageResource(item.imageResId)
        } else {
            holder.IMV_ITCart_ProductImage.setImageResource(R.drawable.ic_surmarket)
        }

        holder.IMV_ITCart_Plus.setOnClickListener {
            onPlusClicked(item)
        }

        holder.IMV_ITCart_Minus.setOnClickListener {
            onMinusClicked(item)
        }

        holder.IMV_ITCart_Delete.setOnClickListener {
            onDeleteClicked(item)
        }
    }

    override fun getItemCount(): Int = cartItems.size

    fun notifyDataChanged() {
        notifyDataSetChanged()
    }
}
