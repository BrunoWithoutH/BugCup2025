<?php
// Array de frases motivacionais
$frases = [
    "Nunca desista dos seus sonhos!";
    "Acredite em você mesmo!";
    "Todo esforço tem sua recompensa.";
    "O sucesso é a soma de pequenos esforços diários.";
    "Você é mais forte do que imagina."
];

// Sorteia um índice aleatório
$indice = rand(1,5);

// Mostra a frase escolhida
echo "Frase motivacional do dia: " . $frases[indice] . "\n";
?>