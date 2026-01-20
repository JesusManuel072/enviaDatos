<?php

// Leer JSON enviado por Java
$data = file_get_contents("php://input");

// Guardar en log
file_put_contents("log_receptor.txt", date("Y-m-d H:i:s") . " -> " . $data . "\n", FILE_APPEND);

// Convertir JSON a objeto
$persona = json_decode($data);

// Mostrar datos en HTML (solo para depuración)
echo "<h1> ejecutando script </h1>";

if ($persona) {
    echo "Nombre recibido: " . $persona->nombre . "<br>";
    echo "Apellidos: " . $persona->apellidos . "<br>";
    echo "Edad: " . $persona->edad . "<br>";
} else {
    echo "JSON inválido<br>";
}

// Respuesta JSON para Java
header('Content-Type: application/json');
echo json_encode([
    "status" => "ok",
    "received" => $persona
]);

