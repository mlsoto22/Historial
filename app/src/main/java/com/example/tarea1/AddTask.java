package com.example.tarea1;
import android.content.Intent;
import android.os.Bundle;
import android.util.EventLogTags;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class AddTask extends AppCompatActivity{
    private EditText etTitle;
    private EditText etDescription;
    private EditText etCreatedAt;
    private Button btnSave;
    private Task editableTask;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.addtask);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        initViews();
        etCreatedAt.setFocusable(false);
        etCreatedAt.setClickable(false);
        etCreatedAt.setLongClickable(false);

        if(getIntent()!=null&&getIntent().hasExtra("task")){
            editableTask=(Task) getIntent().getSerializableExtra("task");
            fillFormWithTask(editableTask);
            btnSave.setText("Actualizar tarea");
        }
        else{
            long now = System.currentTimeMillis();
            etCreatedAt.setText(sdf.format(new Date(now)));
        }
        btnSave.setOnClickListener(view->{
            String title=etTitle.getText().toString().trim();
            String description=etDescription.getText().toString().trim();
            if(title.isEmpty()){
                Toast.makeText(this,"Ingrese texto en el título",Toast.LENGTH_SHORT).show();
                return;
                    }
            if(editableTask==null){
                long createdAt=System.currentTimeMillis();
                saveTask(title, description, createdAt);
            }
            else {
                updateTask(editableTask,title,description);
            }

        }
        );
        }
    private void fillFormWithTask(Task task){
        etTitle.setText(task.task_title);
        etDescription.setText(task.task_description!=null?task.task_description:"");
        etCreatedAt.setText(sdf.format(new Date(task.created_at)));
    }
    private void saveTask(String title, String description, long createdAt){
        TaskController taskController = new TaskController(this);
        boolean result = taskController.addTask(title,description,createdAt);
        if (result) {
            Toast.makeText(this, getString(R.string.task_saved_success), Toast.LENGTH_SHORT).show();
            showTaskActivity();
        }
        else{
            Toast.makeText(this, getString(R.string.error_task_save), Toast.LENGTH_SHORT).show();
        }

    }
    private void updateTask(Task task, String Title, String Description){
        TaskController taskController = new TaskController(this);
        task.task_title=Title;
        task.task_description=Description;
        taskController.updateTask(task);
        Toast.makeText(this, "Tarea actualizada correctamente", Toast.LENGTH_SHORT).show();
        showTaskActivity();
    }
    private void showTaskActivity(){
        Intent intent = new Intent(AddTask.this, TaskActivity.class);
        startActivity(intent);
        finish();
    }
    private void initViews(){
        etTitle=findViewById(R.id.etTitle);
        etDescription=findViewById(R.id.etDescription);
        btnSave= findViewById(R.id.btnSave);
        etCreatedAt=findViewById(R.id.etCreatedAt);
    }
}
