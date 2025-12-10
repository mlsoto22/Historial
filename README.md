Nombre del proyecto: Tarea1
Esta tarea tiene la función de guardar, actualizar y borrar tareas, mostrando mensajes de confirmación después de cada una de las acciones
Instrucciones de instalación y ejecución: Necesitan estar las siguientes librerias en el Gradle.KTS:
        implementation(libs.appcompat)
        implementation(libs.material)
        implementation(libs.activity)
        implementation(libs.constraintlayout)
        implementation("androidx.room:room-runtime:2.6.1")
        annotationProcessor("androidx.room:room-compiler:2.6.1")
        testImplementation(libs.junit)
        androidTestImplementation(libs.ext.junit)
        androidTestImplementation(libs.espresso.core)
Estructura de la base de datos: 
CREATE TABLE Tasks (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    task_title TEXT,
    task_description TEXT,
    created_at INTEGER,
    is_completed INTEGER NOT NULL
);

<img width="483" height="1019" alt="image" src="https://github.com/user-attachments/assets/90668c46-72c0-44a1-aa4a-95f0b784c4bc" />
<img width="463" height="1007" alt="image" src="https://github.com/user-attachments/assets/2f1df9ae-3e22-45fa-88f8-d25baf63b221" />
<img width="474" height="1015" alt="image" src="https://github.com/user-attachments/assets/b5f735f7-87f7-404e-8b80-6bfea520fceb" />
<img width="473" height="1006" alt="image" src="https://github.com/user-attachments/assets/cadebf55-8787-4aaa-8f00-4b2e620e51ef" />


