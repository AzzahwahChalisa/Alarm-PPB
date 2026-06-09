package com.anin.menuvigasi;

import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private FragmentContainerView fragmentContainer;
    private View mainContent;
    private FloatingActionButton fabAdd;

    private RecyclerView recyclerView;
    private AlarmAdapter adapter;
    private ArrayList<Alarm> alarmList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fragmentContainer = findViewById(R.id.fragment_container);
        mainContent = findViewById(R.id.main_content);
        fabAdd = findViewById(R.id.fab_add);
        recyclerView = findViewById(R.id.recyclerViewAlarm);

        alarmList = new ArrayList<>();

        adapter = new AlarmAdapter(alarmList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {

            EditText inputNama = new EditText(this);
            inputNama.setHint("Nama Alarm");

            new AlertDialog.Builder(this)
                    .setTitle("Tambah Alarm")
                    .setView(inputNama)

                    .setPositiveButton("Lanjut", (dialog, which) -> {

                        String input = inputNama
                                .getText()
                                .toString()
                                .trim();

                        final String nama;

                        if (input.isEmpty()) {
                            nama = "Alarm";
                        } else {
                            nama = input;
                        }

                        Calendar calendar = Calendar.getInstance();

                        TimePickerDialog timePicker =
                                new TimePickerDialog(
                                        MainActivity.this,

                                        (view, hourOfDay, minute) -> {

                                            String jam =
                                                    String.format(
                                                            "%02d:%02d",
                                                            hourOfDay,
                                                            minute
                                                    );

                                            alarmList.add(
                                                    new Alarm(
                                                            nama,
                                                            jam,
                                                            true
                                                    )
                                            );

                                            adapter.notifyItemInserted(
                                                    alarmList.size() - 1
                                            );
                                        },

                                        calendar.get(Calendar.HOUR_OF_DAY),
                                        calendar.get(Calendar.MINUTE),
                                        true
                                );

                        timePicker.show();
                    })

                    .setNegativeButton("Batal", null)
                    .show();
        });

        getSupportFragmentManager()
                .addOnBackStackChangedListener(
                        new FragmentManager.OnBackStackChangedListener() {
                            @Override
                            public void onBackStackChanged() {

                                if (getSupportFragmentManager()
                                        .getBackStackEntryCount() > 0) {

                                    fragmentContainer.setVisibility(View.VISIBLE);
                                    mainContent.setVisibility(View.GONE);

                                } else {

                                    fragmentContainer.setVisibility(View.GONE);
                                    mainContent.setVisibility(View.VISIBLE);
                                }
                            }
                        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(
                R.menu.options_menu,
                menu
        );
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menu_alarm) {

            getSupportFragmentManager().popBackStack();
            return true;
        }

        if (id == R.id.menu_stopwatch) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(
                            R.id.fragment_container,
                            new StopwatchFragment()
                    )
                    .addToBackStack(null)
                    .commit();

            return true;
        }

        if (id == R.id.menu_profile) {

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(
                            R.id.fragment_container,
                            new ProfileFragment()
                    )
                    .addToBackStack(null)
                    .commit();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}