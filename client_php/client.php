<?php
/**
 * TP1 - Atelier SOA : Client PHP consommateur du service REST Java
 * Fournisseur REST: http://localhost:8099/utilisateurs
 */

class Utilisateur {
    public $login;
    public $pwd;
    public $mail;

    // Méthode pour convertir un objet stdClass en objet Utilisateur
    public static function fromStdClass($obj) {
        $instance = new self();
        if (isset($obj->login)) $instance->login = $obj->login;
        if (isset($obj->pwd)) $instance->pwd = $obj->pwd;
        if (isset($obj->mail)) $instance->mail = $obj->mail;
        return $instance;
    }

    public function __toString() {
        return "Login: " . $this->login . " | Password: " . $this->pwd . " | Mail: " . $this->mail;
    }
}

// URL de base du service REST
$baseUrl = 'http://localhost:8099/utilisateurs';

function callRest($url, $method = 'GET', $data = null) {
    $ch = curl_init($url);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_CUSTOMREQUEST, $method);

    if ($data !== null) {
        $payload = json_encode($data);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $payload);
        curl_setopt($ch, CURLOPT_HTTPHEADER, [
            'Content-Type: application/json',
            'Content-Length: ' . strlen($payload)
        ]);
    }

    $response = curl_exec($ch);
    $httpCode = curl_getinfo($ch, CURLINFO_HTTP_CODE);

    if (curl_errno($ch)) {
        $error = curl_error($ch);
        curl_close($ch);
        return ['error' => $error, 'code' => $httpCode];
    }
    curl_close($ch);
    return ['body' => $response, 'code' => $httpCode];
}

// Détection de l'environnement (CLI ou Web)
$isCli = (php_sapi_name() === 'cli');
$br = $isCli ? "\n" : "<br/>";

if (!$isCli) {
    echo "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>Client PHP - Service REST Utilisateurs</title>";
    echo "<style>body{font-family:Arial,sans-serif;margin:30px;line-height:1.6;background:#f4f7f6;}";
    echo ".card{background:white;padding:20px;border-radius:8px;box-shadow:0 2px 4px rgba(0,0,0,0.1);margin-bottom:20px;}";
    echo "h1,h2{color:#2c3e50;} pre{background:#272822;color:#f8f8f2;padding:12px;border-radius:5px;}";
    echo ".badge{background:#3498db;color:white;padding:4px 8px;border-radius:4px;font-size:0.9em;}";
    echo "</style></head><body>";
    echo "<div class='card'><h1>TP1 SOA : Client PHP (Consommateur REST)</h1>";
    echo "<p>Endpoint cible : <code>" . htmlspecialchars($baseUrl) . "</code></p></div>";
}

echo $isCli ? "=== TP1 SOA : CLIENT PHP REST ===\n" : "<div class='card'><h2>1. Insertion d'un utilisateur (POST)</h2>";
// 1. POST (Création)
$newUser = [
    'login' => 'etudiant_soa',
    'pwd'   => 'SecretPass2026',
    'mail'  => 'etudiant.soa@isetjb.rnu.tn'
];
$resPost = callRest($baseUrl . '/', 'POST', $newUser);
echo "Envoi POST avec données: " . json_encode($newUser) . $br;
echo "HTTP Code: " . $resPost['code'] . $br;
echo "Réponse serveur: " . ($resPost['body'] ?? $resPost['error']) . $br;
if (!$isCli) echo "</div>";

// 2. GET ALL (Liste)
if (!$isCli) echo "<div class='card'><h2>2. Récupération de tous les utilisateurs (GET /utilisateurs)</h2>";
echo ($isCli ? "\n--- Liste des utilisateurs (GET) ---\n" : "");
$resGet = callRest($baseUrl . '/', 'GET');
if (isset($resGet['body'])) {
    $liste = json_decode($resGet['body']);
    if (is_array($liste)) {
        echo "Nombre d'utilisateurs trouvés: " . count($liste) . $br;
        foreach ($liste as $item) {
            $utilisateur = Utilisateur::fromStdClass($item);
            echo "Objet : " . $utilisateur . $br;
        }
    } else {
        echo "Format inattendu: " . $resGet['body'] . $br;
    }
} else {
    echo "Erreur cURL : " . $resGet['error'] . $br;
}
if (!$isCli) echo "</div>";

// 3. GET Details (Recherche par login)
if (!$isCli) echo "<div class='card'><h2>3. Détails d'un utilisateur par login (GET /utilisateurs/etudiant_soa)</h2>";
echo ($isCli ? "\n--- Détails utilisateur (GET /etudiant_soa) ---\n" : "");
$resDetails = callRest($baseUrl . '/etudiant_soa', 'GET');
if (isset($resDetails['body']) && !empty($resDetails['body'])) {
    $obj = json_decode($resDetails['body']);
    if ($obj) {
        $userObj = Utilisateur::fromStdClass($obj);
        echo "Détails trouvés : " . $userObj . $br;
    }
}
if (!$isCli) echo "</div>";

// 4. PUT (Mise à jour)
if (!$isCli) echo "<div class='card'><h2>4. Mise à jour de l'utilisateur (PUT)</h2>";
echo ($isCli ? "\n--- Mise à jour utilisateur (PUT) ---\n" : "");
$updateData = [
    'login' => 'etudiant_soa',
    'pwd'   => 'NewPassword2026!',
    'mail'  => 'updated.email@isetjb.rnu.tn'
];
$resPut = callRest($baseUrl . '/', 'PUT', $updateData);
echo "Envoi PUT avec données: " . json_encode($updateData) . $br;
echo "HTTP Code: " . $resPut['code'] . $br;
echo "Réponse serveur après MAJ: " . ($resPut['body'] ?? $resPut['error']) . $br;
if (!$isCli) echo "</div>";

// 5. GET ALL Vérification
if (!$isCli) echo "<div class='card'><h2>5. Vérification après mise à jour (GET)</h2>";
echo ($isCli ? "\n--- Vérification liste après MAJ ---\n" : "");
$resCheck = callRest($baseUrl . '/', 'GET');
if (isset($resCheck['body'])) {
    $liste = json_decode($resCheck['body']);
    if (is_array($liste)) {
        foreach ($liste as $item) {
            $utilisateur = Utilisateur::fromStdClass($item);
            echo "Objet : " . $utilisateur . $br;
        }
    }
}
if (!$isCli) echo "</div>";

if (!$isCli) {
    echo "</body></html>";
}
