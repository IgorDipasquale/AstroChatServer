<?php
    require __DIR__ . "/../assets/dbConn.php";
    require __DIR__ ."/../assets/alert.php";
    $conn = Database::getInstance()->getConnection();
    $alert = null;
    $message = null;

    if(isset($_POST["submitBtn"])){
        $username = $_POST["username"];
        $email = $_POST["email"];
        $password = $_POST["password"];

        if($username != '' and $email != '' and $password!=''){
            $sqlQuery = "SELECT username, email FROM utenti WHERE username=? OR email=?";
            $stmt = $conn->prepare($sqlQuery);

            if(!$stmt){
                die("Connessione fallita" . $conn->connect_error);
            }


            $stmt->bind_param("ss",$username, $email);

            $stmt->execute();

            $result = $stmt->get_result();

            if($result->num_rows == 0){
                $sqlQuery = "INSERT INTO utenti(username, email, password) VALUES (?,?,?)";
                $stmt = $conn->prepare($sqlQuery);

                if(!$stmt){
                    die("Connessione fallita" . $conn->connect_error);
                }

                $stmt->bind_param("sss",$username, $email, $password);
                $stmt->execute();

                $alert = AlertType::GREEN;
                $message = "Registrazione effettuata con successo";
                echo "<script>
                        setTimeout(function() {
                            window.location.href = '../login';
                        }, 3000);
                       </script>";
                
                
            }else{
                $alert = AlertType::YELLOW;
                $message = "Utente già registrato. Effettua il login";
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
    <link rel="stylesheet" href="/registration/style.css">
</head>
<body>
    <div class="container">
        <img src="../imgs/AstroChat.png">
        <form class="form" method="POST" action="/registration">

            <div class="maintitle">
                <h1>Benvenuto su <span class="title">AstroChat</span></h1>
                <p class="message <?php if(isset($alert))echo $alert->getCssClass()?>"><?php if(isset($message))echo $alert->getIcon().' '.$message?></p>
            </div>
            
            <div class="inputs">
                <div class="input">
                    <i class="ri-user-fill"></i>
                    <input type="text" name="username" placeholder="Inserisci l'username" class="username">
                </div>
                <div class="input">
                    <i class="ri-mail-fill"></i>
                    <input type="email" name="email" placeholder="Inserisci l'email" class="email">
                </div>
                <div class="input">
                    <i class="ri-lock-unlock-fill"></i>
                    <input type="password" name="password" placeholder= "Inserisci la password" class="password">
                </div>
                <input type="submit" class="submitBtn"  name="submitBtn" value="Registrati">
            </div>

            <p>Hai già un account? <a href="../login">Accedi</a></p>
        </form>
    </div>

      

    
</body>
</html>