package com.example.listacompra;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerArticulos;
    private EditText etNombre;
    private EditText etCantidad;
    private Button btnAgregar;
    private ListView listViewCompra;

    private List<Item> items;
    private ShoppingListAdapter adapter;

    private String[] nombres;
    private int[] imagenes = {
            R.drawable.manzana,
            R.drawable.platanos,
            R.drawable.naranja,
            R.drawable.pan,
            R.drawable.leche
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //enlazo las vistas xml

        spinnerArticulos = findViewById(R.id.spinnerArticulos);
        etNombre = findViewById(R.id.etNombre);
        etCantidad = findViewById(R.id.etCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        listViewCompra = findViewById(R.id.listViewCompra);

        //nombrea desde el strings.xml y adaptador con imagenes

        nombres = getResources().getStringArray(R.array.articulos);
        AdaptadorSpinner adaptadorSpinner = new AdaptadorSpinner(this, nombres, imagenes);
        spinnerArticulos.setAdapter(adaptadorSpinner);

        //la lista empieza vacia y se pone el adaptador

        items = new ArrayList<>();
        adapter = new ShoppingListAdapter(this, items);
        listViewCompra.setAdapter(adapter);


        registerForContextMenu(listViewCompra);

        //añadimos el boton de "Añadir"

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                anadirArticulo();
            }
        });
    }

    //añade un articulo a la lista
    private void anadirArticulo() {
        String nombre = etNombre.getText().toString().trim();
        String cantidad = etCantidad.getText().toString().trim();
        int posicion = spinnerArticulos.getSelectedItemPosition();

        if (cantidad.isEmpty()) {
            Toast.makeText(this, R.string.falta_cantidad, Toast.LENGTH_SHORT).show();
            return;
        }



        int imagen;
        if (nombre.isEmpty()) {
            nombre = nombres[posicion];
            imagen = imagenes[posicion];
        } else {
            imagen = 0;
        }

        items.add(new Item(imagen, nombre, cantidad));
        adapter.notifyDataSetChanged();

        etNombre.setText("");
        etCantidad.setText("");
    }

    //cargamos el menu contextual

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.menu_contexto, menu);
    }

    //lo que hace cada opcion del menu contextual

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (item.getItemId() == R.id.menu_anadir) {
            anadirArticulo();
            return true;
        } else if (item.getItemId() == R.id.menu_eliminar) {
            items.remove(info.position);
            adapter.notifyDataSetChanged();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
