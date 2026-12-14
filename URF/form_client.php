<?php
session_start();

// qui mettiamo tutti i campi con il tipo e la regex per controllarli
$campi = [
    "nome" => ["Nome", "text", "/^[a-zA-Z ]{2,}$/"],
    "cognome" => ["Cognome", "text", "/^[a-zA-Z ]{2,}$/"],
    "data_nascita" => ["Data di nascita", "date", "/^[0-9]{4}-[0-9]{2}-[0-9]{2}$/"],
    "luogo_nascita" => ["Comune di nascita", "text", "/^[a-zA-Z ]{2,}$/"],
    "codice_fiscale" => ["Codice fiscale", "text", "/^[A-Z0-9]{16}$/i"],
    "sesso" => ["Sesso", "select", ""],
    "indirizzo" => ["Indirizzo", "text", "/^[a-zA-Z0-9 ]{2,}$/"],
    "comune_residenza" => ["Comune di residenza", "text", "/^[a-zA-Z ]{2,}$/"],
    "cap" => ["CAP", "text", "/^[0-9]{5}$/"],
    "email" => ["Email", "email", "/^[^ ]+@[^ ]+\.[a-zA-Z]{2,}$/"],
    "telefono" => ["Telefono", "tel", "/^[0-9+ ]{6,15}$/"]
];

// qui creiamo gli array per salvare i dati e gli errori
$errori = [];
$valori = [];

// qui prendiamo i dati inseriti e controlliamo se sono validi
if ($_SERVER["REQUEST_METHOD"] === "POST") {
    foreach ($campi as $nome => $campo) {
        $valori[$nome] = "";

        if (isset($_POST[$nome])) {
            $valori[$nome] = trim($_POST[$nome]);
        }

        if ($valori[$nome] == "") {
            $errori[$nome] = "Campo obbligatorio";
        } elseif ($nome == "sesso") {
            if (!in_array($valori[$nome], ["M", "F"])) {
                $errori[$nome] = "Valore non valido";
            }
        } elseif (!preg_match($campo[2], $valori[$nome])) {
            $errori[$nome] = "Valore non valido";
        }
    }

    // qui salviamo i dati se non ci sono errori e ricarichiamo la pagina
    if (count($errori) == 0) {
        $_SESSION["dati"] = $valori;
        header("Location: form_client.php?inviato=1");
        exit;
    }
}

// qui recuperiamo i dati inviati oppure mostriamo il modulo vuoto
if (isset($_GET["inviato"]) && isset($_SESSION["dati"])) {
    $valori = $_SESSION["dati"];
    unset($_SESSION["dati"]);
    $titolo = "Dati ricevuti";
    $testo = "Controlla i dati inviati.";
} else {
    $titolo = "Modulo dati anagrafici";
    $testo = "Inserisci i tuoi dati.";
}

// qui iniziamo a costruire la pagina html
$html = "<!DOCTYPE html><html lang='it'><head><meta charset='UTF-8'><title>$titolo</title><link rel='stylesheet' href='style.css'></head><body><main class='contenitore'><h1>$titolo</h1><p>$testo</p><form method='post'>";

// qui creiamo i campi del modulo e mostriamo gli eventuali errori
foreach ($campi as $nome => $campo) {
    $etichetta = $campo[0];
    $valore = "";

    if (isset($valori[$nome])) {
        $valore = htmlspecialchars($valori[$nome]);
    }

    if (isset($_SESSION["dati"])) {
        $html .= "<label for='$nome'>$etichetta</label>";
        $html .= "<input type='text' id='$nome' value='$valore' readonly>";
    } elseif ($nome == "sesso") {
        $selezionatoM = "";
        $selezionatoF = "";

        if ($valore == "M") {
            $selezionatoM = " checked";
        } elseif ($valore == "F") {
            $selezionatoF = " checked";
        }

        $html . = "<fieldset class='sesso'><legend>$etichetta</legend><div class='sesso-opzioni'><label class='sesso-opzione'><input type='radio' name='sesso' value='M' required$selezionatoM> M</label><label class='sesso-opzione'><input type='radio' name='sesso' value='F' required$selezionatoF> F</label></div></fieldset>";
    } else {
        $html . = "<label for='$nome'>$etichetta</label>";
        $html . = "<input type='{$campo[1]}' id='$nome' name='$nome' value='$valore' required>";
    }

    if (isset($errori[$nome])) {
        $html .= "<p>" . $errori[$nome] . "</p>";
    }
}

// qui mettiamo il link per tornare al modulo oppure il pulsante per inviarlo
if (isset($_SESSION["dati"])) {
    $html .= "<a href='form_client.php'>Torna al modulo</a>";
} else {
    $html .= "<button type='submit'>Invia dati</button>";
}

// qui chiudiamo la pagina e la stampiamo a schermo
$html .= "</form></main></body></html>";

print $html;
?>