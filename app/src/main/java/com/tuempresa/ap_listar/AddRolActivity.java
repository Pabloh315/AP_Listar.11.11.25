package com.tuempresa.ap_listar;

import android.view.View;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class AddRolActivity extends AppCompatActivity {
    EditText edtNombreRol, edtDescripcionRol;

    button btnGuardarRol;

    ListView lvRoles;

    DBSalar db;

    ArrayList<Rol> adapter;

    ArrayList<Rol> listaRoles;

    edit NombreRol = findViewById(R.id.etNombreRol);
    edit DescripcionRol = findViewById(R.id.etDescripcionRol);
    btnGuardarRol =

    findViewById(R.id.btnGuardarRol);

    lvRoles =

    findViewById(R.id.lvRoles);

    db =new

    DBSalar(this);

    cargar Roles();

    btnGuardarRol.setOnClickListener(new View.OnClickListener()

    {
        @Override
        public void onClick (View view){
        String nombre = edtNombreRol.getText().toString().trim();
        String descripcion = edtDescripcionRol.getText().toString();

        if (nombre.isEmpty()) {
            Toast.makeText(AddRolActivity.this, "El nombre del rol es obligatorio", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean exito = db.insertarRol(nombre, descripcion);

        if (exito) {
            Toast.makeText(AddRolActivity.this, "Rol guardado exitosamente", Toast.LENGTH_SHORT).show();
            edtNombreRol.setText("");
            edtDescripcionRol.setText("");
            cargarRoles();
        } else {
            Toast.makeText(AddRolActivity.this, "Error al guardar el rol", Toast.LENGTH_SHORT).show();

        }

    });

    private void cargarRoles() {
        listaRoles = db.obtenerRoles();
        adapter = new ArrayList<>(this, android.R.layout.simple_list_item_1, listaRoles);
        lvRoles.setAdapter(adapter);

}
}
}
//
