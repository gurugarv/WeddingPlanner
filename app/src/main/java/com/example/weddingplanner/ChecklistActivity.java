package com.example.weddingplanner;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChecklistActivity extends AppCompatActivity {

    private EditText etNewTask;
    private Button btnAddTask;
    private RecyclerView rvTasks;
    private TasksAdapter tasksAdapter;
    private ArrayList<String> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checklist);

        etNewTask = findViewById(R.id.etNewTask);
        btnAddTask = findViewById(R.id.btnAddTask);
        rvTasks = findViewById(R.id.rvTasks);

        taskList = new ArrayList<>();
        tasksAdapter = new TasksAdapter(taskList);

        rvTasks.setLayoutManager(new LinearLayoutManager(this));
        rvTasks.setAdapter(tasksAdapter);

        btnAddTask.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newTask = etNewTask.getText().toString().trim();
                if (TextUtils.isEmpty(newTask)) {
                    Toast.makeText(ChecklistActivity.this, "Please enter a task", Toast.LENGTH_SHORT).show();
                } else {
                    taskList.add(newTask);
                    tasksAdapter.notifyItemInserted(taskList.size() - 1);
                    etNewTask.setText("");
                    rvTasks.smoothScrollToPosition(taskList.size() - 1);
                }
            }
        });
    }
}
