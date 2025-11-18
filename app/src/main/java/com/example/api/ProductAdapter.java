package com.example.api;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Producto> {
    public ProductAdapter(Context context, List<Producto> productos){
        super(context, 0, productos);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_producto, parent, false);
        }

        Producto p = getItem(position);

        TextView tvProducto = convertView.findViewById(R.id.tvProducto);
        TextView tvPrecio = convertView.findViewById(R.id.tvPrecio);

        tvProducto.setText(p.getProducto1());
        tvPrecio.setText("Precio: "+p.getPrecio() + "Bs");

        return convertView;
    }

}
