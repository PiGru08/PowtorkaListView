package com.example.listview;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    public EditText editTextTytul, editTextTresc;
    public Button buttonDodaj;
    public ListView listView;
    public ArrayList arrayList = new ArrayList<Notatka>();
    public ArrayAdapter arrayAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editTextTytul = findViewById(R.id.editTextTytul);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listView = findViewById(R.id.listView);
        editTextTresc = findViewById(R.id.editTextTresc);
        arrayList.add(new Notatka("Zakupy","chleb, masło, ser"));
        arrayList.add(new Notatka("Do zrobienia: ", "obiad, umyć podłogi"));
        arrayList.add(new Notatka("weekend","kino, spacer z psem"));
        arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, arrayList);
        listView.setAdapter(arrayAdapter);

        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tytul = editTextTytul.getText().toString();
                String tresc = editTextTresc.getText().toString();
                arrayList.add(new Notatka(tytul,tresc));
                arrayAdapter.notifyDataSetChanged();
            }
        });
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                arrayList.remove(i);
                arrayAdapter.notifyDataSetChanged();
            }
        });

    }
}