<?php
    session_start();
    
    require __DIR__ . "/../assets/dbConn.php";
    $conn = Database::getInstance()->getConnection();

    $loggedID = $_SESSION["loggedID"];
    $sqlQuery = "SELECT username, photoProfileURL,bio FROM utenti WHERE ID = ?";
    $stmt = $conn->prepare($sqlQuery);

    if(!$stmt){
        die("Connessione fallita ". $conn->connect_error);
    }

    $stmt->bind_param("s", $loggedID);
    $stmt->execute();

    $res = $stmt->get_result();

    $row = $res->fetch_assoc();

    $Nfollower = getFollowCount("following", $conn, $loggedID);
    $Nfollowing = getFollowCount("followers", $conn, $loggedID);

    function getFollowCount($type,$conn,$userID) {
        if ($type === "following") {
            
            $column = "followerID"; 
            $value  = $userID;
        } elseif ($type === "followers") {
            
            $column = "followedID"; 
            $value  = $userID;
        }

        $sqlQuery = "SELECT COUNT(*) AS total FROM follows WHERE $column = ?";
        $stmt = $conn->prepare($sqlQuery);

        if (!$stmt) {
            die("Errore nella preparazione della query: " . $conn->error);
        }

        $stmt->bind_param("i", $value);
        $stmt->execute();

        $res = $stmt->get_result();
        $row = $res->fetch_assoc();

        $stmt->close();

        return (int) $row['total'];
    }



?>


<!DOCTYPE html>
<html lang="en">
<head>
    <link rel="icon" href="data:;base64,iVBORw0KGgo=">
    <script src="/homepage/script.js" defer></script>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="icon" type="image/svg+xml" href="../imgs/logo.svg">
    <link rel="stylesheet" href="/homepage/style.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/remixicon/4.6.0/remixicon.css" integrity="sha512-kJlvECunwXftkPwyvHbclArO8wszgBGisiLeuDFwNM8ws+wKIw0sv1os3ClWZOcrEB2eRXULYUsm8OVRGJKwGA==" crossorigin="anonymous" referrerpolicy="no-referrer" />
    <title>Homepage</title>
</head>
<body>
    <div class="container">
        <div class="sidebar">
            <div class="logo">
                <img src="../imgs/AstroChat.png" class="logo">
                <div class="profile-desc">
                    <img src="<?php echo $row["photoProfileURL"];?>" class="profile">
                    <h1 class="profileName"><?php echo $row["username"];?></h1>
                </div>
                
            </div>

            <ul class="links">
                <li data-section="home"><i class="ri-home-fill"></i><span class="title">Home</span></li>
                <li data-section="showTime"><i class="ri-play-large-fill"></i> <span class="title">Show Time</span></li>
                <li data-section="newFriend" class="active"><i class="ri-group-3-fill"></i><span class="title">Trova nuovi amici</span></li>
                <li data-section="messages"><i class="ri-send-plane-fill"></i><span class="title">Messaggi</span></li>
                <li data-section="notifications"><i class="ri-notification-3-fill"></i><span class="title">Notifiche</span></li>
                <li data-section="newPost"><i class="ri-add-large-fill"></i><span class="title">Crea un nuovo post</span></li>
                <li data-section="profile"> <img src="<?php echo $row["photoProfileURL"];?>" class="profile"><span class="title">Profilo</span></li>
            </ul>
        </div>

        <div class="contentSide">

            <section class="newFriend section" data-section="newFriend">
                <h1 class="title">Trova nuovi amici</h1>
                <div class="containerCard">
                    <div class="card">
                        <div class="lines">
                        </div>
                        <img src="" class="imgPost">
                        <div class="profile">
                            <img src="" class="profileImg">
                            <h1 class="username"></h1>
                        </div>
                    </div>

                    <form class="buttons" method="POST" action="/homepage/newFriend.php">
                        <input type="hidden" name="user_id" class="userIdInput" value="">
                        <button type="submit" name="action" value="unfollow"  class="unfollow" style="--color: var(--darkred)"><i class="ri-user-unfollow-fill"></i></button>
                        <button type="submit" name="action" value="follow"  class= "follow" style="--color: var(--darkgreen)"><i class="ri-user-add-fill"></i></button>
                        <button style="--color: var(--darkblue)"><i class="ri-send-plane-fill"></i></button>
                    </form>
                </div>
            </section>


            <section class="newPost section disabled" data-section="newPost">
                <form action="/homepage/upload.php" method="POST" enctype="multipart/form-data">
                     <h1>Creazione di nuovo post</h1>

                <div class="post">
                    <div class="selectMedia">
                        <div class="choosenFile vids">

                        </div>

                        <div class="choose">
                            <input type="file" name="media" id="media" class="postMedia" accept="image/*, video/*">
                            <i class="ri-image-fill"></i>
                            <label for="media">Seleziona un video o un immagine</label>
                            <button type="button" class="uploadMedia">Carica il video o l'immagine</button>
                        </div>
                    </div>

                    <div class="selectDescr">
                        <div class="descr">
                            <p>Descrizione: </p>
                            <textarea placeholder="Suggerimento: Che bella giornata oggi" class="descriptPost" name="description"></textarea>
                        </div>
                        <div class="selectAudio">
                            <div class="choosenFile audio">
                                <div class="mediaPicked">
                                    
                                </div>
                            </div>
                            <div class="choose">
                                <input type="file" name="audio" id="audio" class="postAudio" accept="audio/*">
                                <i class="ri-music-2-fill"></i>
                                <label for="media">Seleziona un audio</label>
                                <button type="button" class="uploadAudio">Carica l'audio</button>
                            </div>
                            
                        </div>
                        
                    </div>
                </div>
                    <button type="submit" class="pubblicaPost" name="postContent">Pubblica</button>
                </form>
               




            </section>

            <section class="showTime section disabled" data-section="showTime">
                <div class="video">
                    
                    <video src="/vids/prova.mp4" autoplay muted></video>
                    <audio src="/audios/musicaProva.mp3" autoplay></audio>

                    <i class="ri-play-fill playButton active"></i>

                    <i class="ri-volume-up-line volumeBtn"></i>


                    <div class="account-desc">
                        <img src="/imgs/fotoProva.jpeg">
                        <h1>Marta1011@binary</h1>
                        <button>Segui</button>
                    </div>


                    <ul class="icons">
                        <li><i class="ri-heart-fill"></i><span class="likes">6k</span></li>
                        <li><i class="ri-chat-1-fill"></i><span class="comments">755</span></li>
                        <li><i class="ri-book-marked-fill"></i></li>
                    </ul>

                    <div class="descr">
                        <p class="text">Faccio delle cazzate assurde</p>
                        <img src="/imgs/provaCover.jpg" class="music">
                    </div>
                </div>

                <div class="commentPart">
                    
                </div>
            </section>
            <section class="profile section disabled " data-section="profile">
                <div class="description">
                   <img src="<?php echo $row["photoProfileURL"] ?>" class="profile">
                    <h1 class="profileName"><?php echo $row["username"];?></h1>
                    <div class="info">
                        <div class="infoBlock">
                            <h1 class="following"><?php echo $Nfollower;?></h1>
                            <h3>Seguiti</h3>
                        </div>
                        <div class="infoBlock">
                            <h1 class="follower"><?php echo $Nfollowing;?></h1>
                            <h3>Follower</h3>
                        </div>
                        <div class="infoBlock">
                            <h1 class="likes"><?php echo 0?></h1>
                            <h3>Likes</h3>
                        </div>
                    </div>

                    <div class="buttons disabled">
                        <button class="follow">Segui</button>
                        <button class="sendMessage">Messaggio</button>
                    </div>


                    <p class="bio"><?php echo $row["bio"]!==null ? $row["username"] : "..." ;?>
                    </p>
                </div>
                <div class="posts">
                    <div class="buttons">
                        <button class="videos active"><i class="ri-video-on-fill"></i></button>
                        <button class="photos "><i class="ri-camera-fill"></i></button>
                    </div>

                    <div class="videoPost">

                        <?php
                            $sqlQuery = "SELECT mediaUrl,views, mediatype FROM posts WHERE userID =?";
                            $stmtPosts = $conn->prepare( $sqlQuery);
                            $stmtPosts->bind_param("s", $loggedID);
                            $stmtPosts->execute();

                            $res = $stmtPosts->get_result();

                            if($res->num_rows>0){
                                while($post = $res->fetch_assoc()){
                                    if($post["mediatype"] == "video"){
                                        echo '<div class="post">
                                        <video class="content" src="'.$post['mediaUrl'].'"></video>
                                        <div class="detail"><i class="ri-eye-fill"></i> <span class="views">'.$post['views'].'</span></div>
                                        </div>';
                                    }
                                    
                                }
                            }

                        ?>

                       
                    </div>

                    <div class="photoPost disabled">
                         <?php
                            $sqlQuery = "SELECT mediaUrl,views,mediatype FROM posts WHERE userID =?";
                            $stmtPosts = $conn->prepare( $sqlQuery);
                            $stmtPosts->bind_param("s", $loggedID);
                            $stmtPosts->execute();

                            $res = $stmtPosts->get_result();

                            if($res->num_rows>0){
                                while($post = $res->fetch_assoc()){
                                    
                                    
                                    if($post['mediatype'] == "image"){
                                        echo '<div class="post">
                                        <img class="content" src="'. $post['mediaUrl'].'">
                                        <div class="detail"><i class="ri-eye-fill"></i> <span class="views">'.$post['views'].'</span></div>
                                    </div>';
                                    }
                                    
                                }
                            }

                        ?>

                        

                        
                    </div>
                </div>
                

            </section>
        </div>
    </div>
</body>
</html>