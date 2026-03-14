<?php
// Permisos para que la App de Android pueda comunicarse sin bloqueos
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: GET, POST, PUT, DELETE");
header("Content-Type: application/json; charset=UTF-8");

include 'conexion.php';

// Detectamos qué acción quiere hacer Android (GET, POST, PUT o DELETE)
$metodo = $_SERVER['REQUEST_METHOD'];

// Extraemos el código del alumno si viene en la URL (Ejemplo: alumno.php/A001)
$path_info = isset($_SERVER['PATH_INFO']) ? $_SERVER['PATH_INFO'] : '/';
$partes = explode('/', $path_info);
$cod_alu = isset($partes[1]) ? $partes[1] : '';

switch($metodo) {
    case 'GET':
        if ($cod_alu != '') {
            // Consultar UN solo alumno (Botón Buscar)
            $sql = "SELECT * FROM alumno WHERE codigo_alumno = '$cod_alu'";
            $resultado = $conexion->query($sql);
            if ($resultado->num_rows > 0) {
                echo json_encode($resultado->fetch_assoc());
            } else {
                echo json_encode(null); // No lo encontró
            }
        } else {
            // Listar TODOS los alumnos (Pantalla ListarActivity)
            // Hacemos un JOIN para traer el nombre del distrito y que el RecyclerView lo muestre bien
            $sql = "SELECT a.*, d.nombre_distrito AS distrito 
                    FROM alumno a 
                    LEFT JOIN distrito d ON a.alumno_codigo_distrito = d.codigo_distrito";
            $resultado = $conexion->query($sql);
            $alumnos = array();
            if ($resultado->num_rows > 0) {
                while($fila = $resultado->fetch_assoc()) {
                    array_push($alumnos, $fila);
                }
            }
            echo json_encode($alumnos);
        }
        break;

    case 'POST':
        // Registrar un nuevo alumno (Botón Guardar)
        // Retrofit envía los datos empaquetados en un archivo JSON, así los abrimos:
        $datos = json_decode(file_get_contents('php://input'), true);
        
        $cod = $datos['codigo_alumno'];
        $nom = $datos['nombre'];
        $ape = $datos['apellido'];
        $dni = $datos['numero_dni'];
        $gen = $datos['genero'];
        $dir = $datos['direccion'];
        $ce = $datos['correo_electronico'];
        $cod_dis = $datos['alumno_codigo_distrito'];

        $sql = "INSERT INTO alumno (codigo_alumno, nombre, apellido, numero_dni, genero, direccion, correo_electronico, alumno_codigo_distrito) 
                VALUES ('$cod', '$nom', '$ape', '$dni', '$gen', '$dir', '$ce', '$cod_dis')";
        
        if ($conexion->query($sql) === TRUE) {
            echo json_encode(["mensaje" => "Registrado"]);
        } else {
            echo json_encode(["error" => "Error al registrar"]);
        }
        break;

    case 'PUT':
        // Editar un alumno existente (Botón Editar)
        $datos = json_decode(file_get_contents('php://input'), true);
        
        $cod = $datos['codigo_alumno'];
        $nom = $datos['nombre'];
        $ape = $datos['apellido'];
        $dni = $datos['numero_dni'];
        $gen = $datos['genero'];
        $dir = $datos['direccion'];
        $ce = $datos['correo_electronico'];
        $cod_dis = $datos['alumno_codigo_distrito'];

        $sql = "UPDATE alumno SET nombre='$nom', apellido='$ape', numero_dni='$dni', genero='$gen', direccion='$dir', correo_electronico='$ce', alumno_codigo_distrito='$cod_dis' 
                WHERE codigo_alumno='$cod'";
        
        if ($conexion->query($sql) === TRUE) {
            echo json_encode(["mensaje" => "Editado"]);
        } else {
            echo json_encode(["error" => "Error al editar"]);
        }
        break;

    case 'DELETE':
        // Borrar un alumno (Botón Borrar)
        if ($cod_alu != '') {
            $sql = "DELETE FROM alumno WHERE codigo_alumno = '$cod_alu'";
            if ($conexion->query($sql) === TRUE) {
                echo json_encode(["mensaje" => "Borrado"]);
            } else {
                echo json_encode(["error" => "Error al borrar"]);
            }
        }
        break;
}

$conexion->close();
?>