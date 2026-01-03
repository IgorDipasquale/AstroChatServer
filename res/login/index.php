<?php
    session_start();
    require __DIR__ . "/../assets/dbConn.php";
    require __DIR__ ."/../assets/alert.php";
    $conn = Database::getInstance()->getConnection();
    $alert = null;
    $message = null;
    $loggedID = null;

    if(isset($_POST["submitBtn"])){
        $username = $_POST["username"];
        $password = $_POST["password"];

        if($username != '' and $password !=''){
            $sqlQuery = "SELECT username, password, ID FROM utenti WHERE username = ? AND password = ?";
            $stmt=  $conn->prepare($sqlQuery);

            if(!$stmt){
                die("Connessione fallita ".$conn->connect_error);
            }

            $stmt->bind_param("ss", $username, $password);

            $stmt->execute();

            $res = $stmt->get_result();

            if($res->num_rows == 1){
                $alert = AlertType::GREEN;
                $row = $res->fetch_assoc();
                $loggedID = $row["ID"];
                $_SESSION["loggedID"] = $loggedID;
                $message = "Accesso all'account effettuato con successo";
                echo "<script>
                        setTimeout(function() {
                            window.location.href = '../homepage';
                        }, 3000);
                       </script>";
            }else{
                $alert = AlertType::YELLOW;
                $message = "Password e username sbagliati";
            }




        }else{
            $alert = AlertType::RED;
            $message = "Non tutti i campi non sono compilati";
        }
    }

    
?>
<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="icon" href="data:;base64,iVBORw0KGgo=">
    <link rel="icon" type="image/svg+xml" href="../imgs/logo.svg">
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/remixicon/4.6.0/remixicon.css" integrity="sha512-kJlvECunwXftkPwyvHbclArO8wszgBGisiLeuDFwNM8ws+wKIw0sv1os3ClWZOcrEB2eRXULYUsm8OVRGJKwGA==" crossorigin="anonymous" referrerpolicy="no-referrer" />
    <title>AstroChat</title>
    <link rel="stylesheet" href="/login/style.css">
</head>
<body>
    <div class="container">
        <img src="../imgs/AstroChat.png">
        <form class="form" method="POST" action="/login">
            <div class="maintitle">
                <h1>Benvenuto su <span class="title">AstroChat</span></h1>
                 <p class="message <?php if(isset($alert))echo $alert->getCssClass()?>"><?php if(isset($message))echo $alert->getIcon().' '.$message?></p>
            </div>
            <div class="inputs">
                <div class="input">
                    <i class="ri-user-fill"></i>
                    <input type="text" placeholder="Inserisci l'username" class="username" name="username">
                </div>
                <div class="input">
                    <i class="ri-lock-unlock-fill"></i>
                    <input type="password" placeholder="Inserisci la password" class="password" name="password">
                </div>
                <input type="submit" name="submitBtn" class="submitBtn" value="Accedi">
            </div>
            <p>Non sei ancora registrato? <a href="../registration">Registrati</a></p>
        </form>
    </div>
</body>
</html>