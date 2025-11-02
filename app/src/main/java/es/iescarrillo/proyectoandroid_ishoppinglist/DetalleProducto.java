package es.iescarrillo.proyectoandroid_ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetalleProducto extends AppCompatActivity {

    TextView infoId, infoNombre, infoNota, infoEstado;
    EditText inputNombre, inputDescripcion;
    CheckBox cajaEstado;
    Button botonVolver, botonEditar;

    Producto productoSeleccionado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_producto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        infoId = findViewById(R.id.informacionIdProducto);
        infoNombre = findViewById(R.id.informacionNombreProducto);
        infoNota = findViewById(R.id.informacionNotaInformativaProducto);
        infoEstado = findViewById(R.id.informacionEstadoProducto);

        inputNombre = findViewById(R.id.inputEditarNombreProducto);
        inputDescripcion = findViewById(R.id.inputEditarDescripcionProducto);
        cajaEstado = findViewById(R.id.cajaEstadoProducto);

        botonVolver = findViewById(R.id.botonVolverPrincipal);
        botonEditar = findViewById(R.id.botonEditarProducto);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("PRODUCTO_SELECCIONADO")) {
            productoSeleccionado = (Producto) intent.getSerializableExtra("PRODUCTO_SELECCIONADO");
            mostrarDatosProducto();
        }

        botonVolver.setOnClickListener(v -> finish());

        botonEditar.setOnClickListener(v -> {
            editarProducto();
        });
    }

    // Muestra la información en pantalla
    private void mostrarDatosProducto() {
        infoId.setText(productoSeleccionado.id);
        infoNombre.setText(productoSeleccionado.nombreProducto);
        infoNota.setText(productoSeleccionado.notaInformativa);
        infoEstado.setText(productoSeleccionado.estadoCompra ? "Comprado" : "Pendiente");

        // También rellenamos los campos de edición
        inputNombre.setText(productoSeleccionado.nombreProducto);
        inputDescripcion.setText(productoSeleccionado.notaInformativa);
        cajaEstado.setChecked(productoSeleccionado.estadoCompra);
    }

    // Actualiza el objeto con los datos modificados
    private void editarProducto() {
        String nuevoNombre = inputNombre.getText().toString().trim();
        String nuevaNota = inputDescripcion.getText().toString().trim();
        boolean nuevoEstado = cajaEstado.isChecked();

        productoSeleccionado.nombreProducto = nuevoNombre;
        productoSeleccionado.notaInformativa = nuevaNota;
        productoSeleccionado.estadoCompra = nuevoEstado;

        Intent intent = new Intent();
        intent.putExtra("PRODUCTO_EDITADO", productoSeleccionado);
        setResult(RESULT_OK, intent);

        finish(); // vuelve a pantalla principal
    }
}
