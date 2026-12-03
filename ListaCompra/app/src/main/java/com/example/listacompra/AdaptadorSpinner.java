package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class AdaptadorSpinner extends BaseAdapter {

    private Context context;
    private String[] nombres;
    private int[] imagenes;

    public AdaptadorSpinner(Context context, String[] nombres, int[] imagenes) {
        this.context = context;
        this.nombres = nombres;
        this.imagenes = imagenes;
    }

    @Override
    public int getCount() {
        return nombres.length;
    }

    @Override
    public Object getItem(int position) {
        return nombres[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_spinner, parent, false);
        }

        ImageView imgSpinner = convertView.findViewById(R.id.imgSpinner);
        TextView tvSpinner = convertView.findViewById(R.id.tvSpinner);

        imgSpinner.setImageResource(imagenes[position]);
        tvSpinner.setText(nombres[position]);

        return convertView;
    }

    // El desplegable usa el mismo diseño que el elemento seleccionado
    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return getView(position, convertView, parent);
    }
}
