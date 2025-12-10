package com.example.tarea1;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "Tasks"
)
public class Task implements Serializable {
@PrimaryKey(autoGenerate = true)
    public int id;
@ColumnInfo (name = "task_title")
    public String task_title;

@ColumnInfo (name = "task_description")
    public String task_description;

@ColumnInfo (name = "created_at")
    public long created_at;

@ColumnInfo (name = "is_completed")
    public boolean is_completed;


}
