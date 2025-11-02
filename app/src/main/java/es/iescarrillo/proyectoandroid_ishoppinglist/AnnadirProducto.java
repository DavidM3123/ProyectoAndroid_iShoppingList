package es.iescarrillo.proyectoandroid_ishoppinglist;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AnnadirProducto extends AppCompatActivity {

    EditText txtId, txtNombre, txtDescripcion;
    Button btnGuardar, btnCancelar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_annadir_producto);

        txtId = findViewById(R.id.txtIdProducto);
        txtNombre = findViewById(R.id.txtNombreProducto);
        txtDescripcion = findViewById(R.id.txtDescripcionProducto);
        btnGuardar = findViewById(R.id.btnGuardarProducto);
        btnCancelar = findViewById(R.id.btnCancelarProducto);

        btnGuardar.setOnClickListener(v -> {
            String id = txtId.getText().toString();
            String nombre = txtNombre.getText().toString();
            String descripcion = txtDescripcion.getText().toString();

            if (id.isEmpty() || nombre.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            Producto nuevo = new Producto(id, nombre, descripcion, false);

            Intent intent = new Intent();
            intent.putExtra("PRODUCTO_NUEVO", nuevo);
            setResult(RESULT_OK, intent);
            finish(); // vuelve a pantalla principal
        });

        btnCancelar.setOnClickListener(v -> finish());
    }
}
