<?php
session_start();
require __DIR__ . "/../assets/dbConn.php";

header("Content-Type: application/json; charset=UTF-8");

$conn = Database::getInstance()->getConnection();
$loggedID = $_SESSION["loggedID"];

$sqlQuery = "
SELECT u.ID, u.username, u.photoProfileURL, p.mediaUrl, p.mediatype
FROM utenti u
INNER JOIN posts p ON p.userID = u.ID
LEFT JOIN follows f 
    ON f.followedID = u.ID AND f.followerID = ?
WHERE u.ID != ?
  AND f.followedID IS NULL
";

$stmt = $conn->prepare($sqlQuery);
$stmt->bind_param("ii", $loggedID, $loggedID);
$stmt->execute();
$res = $stmt->get_result();

$users = [];

while ($row = $res->fetch_assoc()) {
    $id = $row["ID"];

    if (!isset($users[$id])) {
        $users[$id] = [
            "id" => $id,
            "username" => $row["username"],
            "photoProfile" => $row["photoProfileURL"],
            "posts" => []
        ];
    }

    if ($row["mediatype"] === "image" && $row["mediaUrl"] !== null) {
        $users[$id]["posts"][] = [
            "mediaUrl" => $row["mediaUrl"]
        ];
    }
}

$users = array_values($users);

if (count($users) === 0) {
    echo json_encode(null);
    exit;
}

$randomUser = $users[random_int(0, count($users) - 1)];

echo json_encode($randomUser, JSON_UNESCAPED_SLASHES);
exit;
?>