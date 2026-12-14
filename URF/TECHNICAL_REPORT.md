# TECHNICAL REPORT

## ANALISI DEL PROBLEMA:

- **Obiettivo** : Simulare il comportamento di un form anagrafico che salva i contenuti della pagina sul lato server.

- **Requisiti funzionali**: L'utente deve essere in grado di:
1. Compilare il form inserendo i dati con una verifica della loro correttezza in termini di sintassi (validazione del codice fiscale, controllo sull'input dei nomi ecc.)
2. Inviare e visualizzare il form con i dati inseriti simulando quindi il comportamento come se fosse una pagina web attiva. 
 - **Requisiti non funzionali**: La pagina deve essere in grado di segnalare eventuali errori se presenti e in quale campo del form.

## Progettazione Architetturale: 

Il client compila il modulo e invia i dati al sistema di validazione. Il server simulato verifica i campi richiesti, salva i valori in una sessione e ricarica la pagina mostrando i dati in sola lettura. Se un campo contiene un errore, il sistema indica il messaggio di errore nella posizione corretta.

```mermaid
flowchart LR
    Client[Client] -->|Invia i dati| Validazione[Modulo di validazione]
    Validazione -->|Controlla sintassi e campi| Form[Form anagrafico]
    Form -->|Salva i dati simulando il server| Server[Sessione / server simulato]
    Server -->|Ricarica la pagina| Output[Pagina con dati in sola lettura]
    Form -->|Errore presente| Errori[Segnalazione del campo errato]
```

## Codice del modulo di validazione

```php
<?php
session_start();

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

$errori = [];
$valori = [];

if ($_SERVER["REQUEST_METHOD"] === "POST") {
    foreach ($campi as $nome => $campo) {
        $valori[$nome] = trim($_POST[$nome] ?? "");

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

    if (count($errori) == 0) {
        $_SESSION["dati"] = $valori;
        header("Location: form_client.php?inviato=1");
        exit;
    }
}
```


