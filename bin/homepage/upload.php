
<?php
session_start();
require __DIR__ . "/../assets/dbConn.php";
$loggedID = $_SESSION["loggedID"];

$conn = Database::getInstance()->getConnection();


if (isset($_REQUEST["postContent"])) {

    $hasMedia = isset($_FILES["media"]) && $_FILES["media"]["error"] === UPLOAD_ERR_OK;
    $hasAudio = isset($_FILES["audio"]) && $_FILES["audio"]["error"] === UPLOAD_ERR_OK;

    if ($hasMedia) {

        $media = $_FILES["media"];
        $descr = $_POST["description"] ?? "...";

        $newNameMedia = getRandomName($media);
        
        $coverPath = null;
        $coverUrl = null;
        if($media["type"] && str_starts_with($media["type"], "video/")){
            $folderM = "/../vids/";
            $mediaType = "video";
            $mediaUrl = "/vids/";
        }else{
            $folderM = "/../imgs/";
            $mediaType = "image";
            $mediaUrl = "/imgs/";
        }

        $folderMedia = __DIR__ . $folderM . $newNameMedia;

        move_uploaded_file($media["tmp_name"], $folderMedia);
        $mediaUrl  .=$newNameMedia;

      
       
        $audioUrl = null;

        if($hasAudio){
            $audio = $_FILES["audio"];

            $newNameAudio = getRandomName($audio);

            $folderAudio = __DIR__ . "/../audios/" . $newNameAudio;

            move_uploaded_file($audio["tmp_name"], $folderAudio);

            $audioUrl = "/audios/" . $newNameAudio;

        }

        $sqlQuery = "INSERT INTO posts (description, mediatype, mediaUrl, coverUrl, audioUrl, userID) VALUES (?,?,?,?,?,?)";
        $stmt = $conn->prepare($sqlQuery);
        $stmt->bind_param("ssssss", $descr, $mediaType, $mediaUrl, $coverUrl, $audioUrl, $loggedID);
        $stmt->execute();
        
        header("Location: /homepage");
        exit;
    }


    
}

function getRandomName(array $file) {

    $ext = pathinfo($file["name"], PATHINFO_EXTENSION);
    return bin2hex(random_bytes(16)) . "." . $ext;
}
?>
