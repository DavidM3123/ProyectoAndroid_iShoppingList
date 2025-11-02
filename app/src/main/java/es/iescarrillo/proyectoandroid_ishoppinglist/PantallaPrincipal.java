package es.iescarrillo.proyectoandroid_ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class PantallaPrincipal extends AppCompatActivity {

    Spinner listaProductos;
    Button botonAnnadirProduct, botonAnnadirListaPendent;
    Boolean entradaUsuario = false;
    ArrayList<Producto> productosLista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listaProductos = findViewById(R.id.listaProductos);
        botonAnnadirProduct = findViewById(R.id.botonAnnadirProducto);
        botonAnnadirListaPendent = findViewById(R.id.butonAnnadirListaPendiente);

        listaProductos.setOnTouchListener((v, event) -> {
            entradaUsuario = true;
            return false;
        });

        // Cargar los productos iniciales
        datosSpinner();

        listaProductos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (!entradaUsuario) return;

                Producto pSeleccionado = (Producto) parent.getItemAtPosition(position);

                Intent intent = new Intent(PantallaPrincipal.this, DetalleProducto.class);
                intent.putExtra("PRODUCTO_SELECCIONADO", pSeleccionado);
                startActivityForResult(intent, 2);

                Toast.makeText(PantallaPrincipal.this,
                        "Has seleccionado el producto: " + pSeleccionado.nombreProducto,
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // Abrir pantalla Añadir Producto
        botonAnnadirProduct.setOnClickListener(v -> {
            Intent intent = new Intent(this, AnnadirProducto.class);
            startActivityForResult(intent, 1);
        });

        // Abrir pantalla Añadir a Pendientes
        botonAnnadirListaPendent.setOnClickListener(v -> {
            Intent intent = new Intent(this, ListaPendienteProducto.class);
            intent.putExtra("LISTA_PRODUCTOS", productosLista);
            startActivityForResult(intent, 3);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            Producto nuevo = (Producto) data.getSerializableExtra("PRODUCTO_NUEVO");
            productosLista.add(nuevo);
            ((ArrayAdapter) listaProductos.getAdapter()).notifyDataSetChanged();
        }

        if (requestCode == 2 && resultCode == RESULT_OK) {
            Producto editado = (Producto) data.getSerializableExtra("PRODUCTO_EDITADO");

            for (int i = 0; i < productosLista.size(); i++) {
                if (productosLista.get(i).id.equals(editado.id)) {
                    productosLista.set(i, editado);
                    break;
                }
            }

            ((ArrayAdapter) listaProductos.getAdapter()).notifyDataSetChanged();
        }

        if (requestCode == 3 && resultCode == RESULT_OK) {
            Producto actualizado = (Producto) data.getSerializableExtra("PRODUCTO_ACTUALIZADO");

            for (int i = 0; i < productosLista.size(); i++) {
                if (productosLista.get(i).id.equals(actualizado.id)) {
                    productosLista.set(i, actualizado);
                    break;
                }
            }

            ((ArrayAdapter) listaProductos.getAdapter()).notifyDataSetChanged();
        }
    }

    public void datosSpinner() {
        productosLista.clear();
        productosLista.add(new Producto("1001A", "Boniato", "Es un boniato, esta bueno", true));
        productosLista.add(new Producto("1002A", "Mandarina", "Es un citrico muy valorado", false));
        productosLista.add(new Producto("1003A", "Manzana", "Es una manzana de color rojo", false));
        productosLista.add(new Producto("1004A", "Cebolla", "Unas pocas cebollas", true));

        ArrayAdapter<Producto> adapter = new ArrayAdapter<>(this,
                androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,
                productosLista);

        listaProductos.setAdapter(adapter);
    }
}
