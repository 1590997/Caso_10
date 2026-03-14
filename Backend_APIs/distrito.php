<?php
header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");

include 'conexion.php';

$metodo = $_SERVER['REQUEST_METHOD'];

if ($metodo == 'GET') {
    $sql = "SELECT codigo_distrito, nombre_distrito FROM distrito";
    $resultado = $conexion->query($sql);

    $distritos = array();

    if ($resultado->num_rows > 0) {
        while($fila = $resultado->fetch_assoc()) {
            array_push($distritos, $fila);
        }
    }
    
    echo json_encode($distritos);
}

$conexion->close();
?>