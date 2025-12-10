package com.example.tarea1;

import android.content.Context;
import android.util.Log;

import java.util.List;

public class TaskController {
    private final TaskDao taskDao;
    public TaskController (Context context){
        TaskDatabase database= TaskDatabase.getINSTANCE(context);
        taskDao=database.taskDao();
    }
    public boolean addTask(String Title, String description, long createdAt){
        try {
            Task task=new Task();
            task.task_title=Title;
            task.task_description= description;
            task.created_at=createdAt;
            taskDao.insert(task);
            Log.i("TASK_SAVE","Tu tarea se guardó");
            return true;
        }
        catch (Exception e){
            Log.e("TASK_ERROR","Tu tarea no se guardó correctamente"+e.getMessage());
            return false;
        }
    }
    public List<Task> getAllTasks() {
        return taskDao.getAllTasks();
    }

    public void updateTask(Task task) {
        taskDao.update(task);
    }

    public void deleteTask(Task task) {
        taskDao.delete(task);
    }
}
