<?php
session_start();
require __DIR__ . "/../assets/dbConn.php";
$conn = Database::getInstance()->getConnection();
$loggedID = $_SESSION["loggedID"];

    if(isset($_POST["action"])){
        $action = $_POST["action"];
        $userID = $_POST["user_id"];

        if($action == 'follow'){
            $sqlQuery = "INSERT INTO follows (followerID, followedID) VALUES (?,?)";
            $stmt = $conn->prepare($sqlQuery);
            $stmt->bind_param("ii", $loggedID, $userID);
            $stmt->execute();
        }


        header("Location: /homepage");
        exit;
    }
?>