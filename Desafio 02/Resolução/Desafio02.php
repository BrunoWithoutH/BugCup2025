<?php
// Array de frases motivacionais
$frases = array(
    "1Nunca desista dos seus sonhos!",
    "2Acredite em você mesmo!",
    "3Todo esforço tem sua recompensa.",
    "4O sucesso é a soma de pequenos esforços diários.",
    "5Você é mais forte do que imagina."
);

// Sorteia um índice aleatório
$indice = rand(0,4);

// Mostra a frase escolhida
echo "Frase motivacional do dia: " . $frases[$indice] . "\n";
?>