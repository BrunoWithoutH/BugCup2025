<?php

if ($_SERVER["REQUEST_METHOD"] == "GET") {
    $nome = trim($_POST["nome"]);
    $sobrenome = trim($_POST["sobrenome"]);

    $nomeCompleto = $nome + " " + $sobrenome;
    echo "Olá, " . $NomeCompleto . "!"; 

}
?>
