package com.example.listacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategorias;
    private EditText etNombre, etCantidad;
    private Button btnAnadir;
    private ListView lvListaCompra;

    private ArrayList<Item> listaCompra;
    private ShoppingListAdapter shoppingAdapter;

    private ArrayList<CategoriaSpinner> listaCategorias;
    private SpinnerAdapter spinnerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Enlazar vistas
        spinnerCategorias = findViewById(R.id.spinnerCategorias);
        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        btnAnadir = findViewById(R.id.btnAnadir);
        lvListaCompra = findViewById(R.id.lvListaCompra);

        // 2. Configurar Spinner con imágenes
        listaCategorias = new ArrayList<>();
        listaCategorias.add(new CategoriaSpinner(getString(R.string.cat_pan), R.drawable.ic_pan));
        listaCategorias.add(new CategoriaSpinner(getString(R.string.cat_lacteos), R.drawable.ic_leche));
        listaCategorias.add(new CategoriaSpinner(getString(R.string.cat_fruta), R.drawable.ic_manzana));
        listaCategorias.add(new CategoriaSpinner(getString(R.string.cat_carne), R.drawable.ic_carne));

        spinnerAdapter = new SpinnerAdapter(this, listaCategorias);
        spinnerCategorias.setAdapter(spinnerAdapter);

        // 3. Configurar ListView y su adaptador
        listaCompra = new ArrayList<>();
        shoppingAdapter = new ShoppingListAdapter(this, listaCompra);
        lvListaCompra.setAdapter(shoppingAdapter);

        // 4. Registrar el ListView para el menú contextual
        registerForContextMenu(lvListaCompra);

        // 5. Botón Añadir
        btnAnadir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anadirArticulo();
            }
        });
    }

    private void anadirArticulo() {
        String nombre = etNombre.getText().toString().trim();
        String cantidad = etCantidad.getText().toString().trim();

        if (nombre.isEmpty() || cantidad.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_campos), Toast.LENGTH_SHORT).show();
            return;
        }

        CategoriaSpinner categoriaSeleccionada = (CategoriaSpinner) spinnerCategorias.getSelectedItem();
        int imagenId = categoriaSeleccionada.getIconoResId();

        listaCompra.add(new Item(nombre, cantidad, imagenId));
        shoppingAdapter.notifyDataSetChanged();

        etNombre.setText("");
        etCantidad.setText("");
        Toast.makeText(this, getString(R.string.msg_anadido), Toast.LENGTH_SHORT).show();
    }

    // --- MENÚ CONTEXTUAL ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.lvListaCompra) {
            MenuInflater inflater = getMenuInflater();
            inflater.inflate(R.menu.menu_contextual, menu);
        }
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int posicion = info.position;

        int id = item.getItemId();
        if (id == R.id.ctx_anadir) {
            if (!etNombre.getText().toString().trim().isEmpty() && !etCantidad.getText().toString().trim().isEmpty()) {
                anadirArticulo();
            } else {
                Item seleccionado = listaCompra.get(posicion);
                listaCompra.add(new Item(seleccionado.getNombre(), seleccionado.getCantidad(), seleccionado.getImagenResId()));
                shoppingAdapter.notifyDataSetChanged();
                Toast.makeText(this, getString(R.string.msg_anadido), Toast.LENGTH_SHORT).show();
            }
            return true;
        } else if (id == R.id.ctx_eliminar) {
            listaCompra.remove(posicion);
            shoppingAdapter.notifyDataSetChanged();
            Toast.makeText(this, getString(R.string.msg_eliminado), Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }
}