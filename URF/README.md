# Server-Side Scripted Form Validation

## Tecnologie

- PHP 8.3.x
- HTML5
- CSS

## Requisiti

- PHP 8.3+
- Browser
- XAMPP
## Installazione

```bash
git clone https://github.com/teachermarchesan/ps-Thiam-Fadel.git
```

## Funzioni

Il file PHP principale è [URF/form_client.php](./URF/form_client.php) e implementa:

- controllo campi obbligatori
- validazione nome, cognome, data di nascita, comune, CAP, email e telefono
- validazione del sesso con opzioni consentite
- controllo formato codice fiscale
- messaggi di errore per input non validi
- salvataggio temporaneo dei dati validi in sessione

## Documentazione 

Report tecnico: [TECHNICAL_REPORT.md](./TECHNICAL_REPORT.md)

## Screenshot del modulo anagrafico

Se tutti i campi sono compilati correttamente, il modulo viene reinviato:  ![Screenshot modulo](form_esempio.png)

