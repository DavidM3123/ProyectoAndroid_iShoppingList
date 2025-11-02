package es.iescarrillo.proyectoandroid_ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class ListaPendienteProducto extends AppCompatActivity {

    Spinner spinnerProductos;
    Button btnGuardar, btnCancelar;
    ArrayList<Producto> listaProductos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_pendiente_producto);

        spinnerProductos = findViewById(R.id.spinnerPendientes);
        btnGuardar = findViewById(R.id.btnGuardarPendientes);
        btnCancelar = findViewById(R.id.btnCancelarPendientes);

        listaProductos = (ArrayList<Producto>) getIntent().getSerializableExtra("LISTA_PRODUCTOS");

        ArrayList<Producto> filtrados = new ArrayList<>();
        for (Producto p : listaProductos) {
            if (!p.estadoCompra) { // false -> no está pendiente
                filtrados.add(p);
            }
        }

        ArrayAdapter<Producto> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                filtrados
        );
        spinnerProductos.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> {
            if (filtrados.isEmpty()) {
                Toast.makeText(this, "No hay productos disponibles", Toast.LENGTH_SHORT).show();
                return;
            }

            Producto seleccionado = (Producto) spinnerProductos.getSelectedItem();

            seleccionado.estadoCompra = true;

            Intent intent = new Intent();
            intent.putExtra("PRODUCTO_ACTUALIZADO", seleccionado);
            setResult(RESULT_OK, intent);
            finish(); // vuelva al inicio
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}

