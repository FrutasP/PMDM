package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ShoppingListAdapter extends BaseAdapter {

    private Context context;
    private List<Item> items;

    public ShoppingListAdapter(Context context, List<Item> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items.size();
    }

    @Override
    public Object getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_shopping, parent, false);
        }

        ImageView imgArticulo = convertView.findViewById(R.id.imgArticulo);
        TextView tvEmoji = convertView.findViewById(R.id.tvEmoji);
        TextView tvNombre = convertView.findViewById(R.id.tvNombre);
        TextView tvCantidad = convertView.findViewById(R.id.tvCantidad);
        Button btnEliminar = convertView.findViewById(R.id.btnEliminar);

        Item item = items.get(position);

        // Sin imagen (imagen = 0) se muestra el carrito como texto
        if (item.getImagen() == 0) {
            imgArticulo.setVisibility(View.GONE);
            tvEmoji.setVisibility(View.VISIBLE);
        } else {
            imgArticulo.setVisibility(View.VISIBLE);
            tvEmoji.setVisibility(View.GONE);
            imgArticulo.setImageResource(item.getImagen());
        }
        tvNombre.setText(item.getNombre());
        tvCantidad.setText(context.getString(R.string.cantidad_formato, item.getCantidad()));

        // Eliminar el artículo de la lista
        btnEliminar.setOnClickListener(v -> {
            items.remove(position);
            notifyDataSetChanged();
        });

        return convertView;
    }
}
