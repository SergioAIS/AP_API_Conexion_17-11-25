package com.example.ac_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class ProductoAdapter extends ArrayAdapter<Producto> {
    public ProductoAdapter(@NonNull Context context, List<Producto> productos) {
        super(context, 0, productos);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_producto, parent, false);
        }

        Producto p = getItem(position);

        TextView txtProducto = convertView.findViewById(R.id.tvNombre);
        TextView txtPrecio = convertView.findViewById(R.id.tvPrecio);

        txtProducto.setText(p.getProducto1());;
        txtPrecio.setText("Precio: " + p.getPrecio() + "Bs");

        return convertView;
    }
}
