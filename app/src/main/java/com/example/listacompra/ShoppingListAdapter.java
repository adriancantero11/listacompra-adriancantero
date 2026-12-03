package com.example.listacompra;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class ShoppingListAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Item> listaItems;

    public ShoppingListAdapter(Context context, ArrayList<Item> listaItems) {
        this.context = context;
        this.listaItems = listaItems;
    }

    @Override
    public int getCount() {
        return listaItems.size();
    }

    @Override
    public Object getItem(int position) {
        return listaItems.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.item_shopping, parent, false);
        }

        ImageView ivImagen = convertView.findViewById(R.id.ivItemImagen);
        TextView tvNombre = convertView.findViewById(R.id.tvItemNombre);
        TextView tvCantidad = convertView.findViewById(R.id.tvItemCantidad);
        Button btnEliminar = convertView.findViewById(R.id.btnItemEliminar);

        Item itemActual = listaItems.get(position);

        ivImagen.setImageResource(itemActual.getImagenResId());
        tvNombre.setText(itemActual.getNombre());
        tvCantidad.setText(itemActual.getCantidad());

        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listaItems.remove(position);
                notifyDataSetChanged();
            }
        });

        return convertView;
    }
}