package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class SpinnerAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<CategoriaSpinner> categorias;

    public SpinnerAdapter(Context context, ArrayList<CategoriaSpinner> categorias) {
        this.context = context;
        this.categorias = categorias;
    }

    @Override
    public int getCount() {
        return categorias.size();
    }

    @Override
    public Object getItem(int position) {
        return categorias.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return crearVistaPersonalizada(position, convertView, parent);
    }

    @Override
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return crearVistaPersonalizada(position, convertView, parent);
    }

    private View crearVistaPersonalizada(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_spinner, parent, false);
        }

        ImageView ivIcono = convertView.findViewById(R.id.ivSpinnerIcono);
        TextView tvTexto = convertView.findViewById(R.id.tvSpinnerTexto);

        CategoriaSpinner categoria = categorias.get(position);
        ivIcono.setImageResource(categoria.getIconoResId());
        tvTexto.setText(categoria.getNombreCategoria());

        return convertView;
    }
}