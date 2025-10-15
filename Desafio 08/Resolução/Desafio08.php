<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $nome = trim($_POST["nome"]);
    $sobrenome = trim($_POST["sobrenome"]);

    $NomeCompleto = $nome . " " . $sobrenome;

    echo "Olá, " . $NomeCompleto . "!"; 
}
?>
