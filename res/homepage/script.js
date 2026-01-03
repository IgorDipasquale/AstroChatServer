document.addEventListener("DOMContentLoaded", () => {

    /* ===================== SIDEBAR ===================== */
    const links = document.querySelectorAll(".links li");
    const sections = document.querySelectorAll(".contentSide section");

    links.forEach(link => {
        link.addEventListener("click", () => {
            const target = link.dataset.section;

            links.forEach(l => l.classList.remove("active"));
            link.classList.add("active");

            sections.forEach(section => section.classList.add("disabled"));

            const activeSection = document.querySelector(
                `.section[data-section="${target}"]`
            );


            if (activeSection) {
                activeSection.classList.remove("disabled");
            }
        });
    });

    /* ===================== SHOW TIME (PROTETTO) ===================== */
    const video = document.querySelector("video");
    const audio = document.querySelector("audio");
    const playButton = document.querySelector(".playButton");
    const volumeIcon = document.querySelector(".volumeBtn");

    if (video && audio && playButton && volumeIcon) {

        const reels = [
            { video: "/vids/prova.mp4", audio: "/audios/musicaProva.mp3" },
            { video: "/vids/videoplayback.mp4", audio: "/audios/natale.mp3" }
        ];

        let currentReel = 0;
        let isPlayed = false;
        let isMuted = audio.muted;

        function loadReel(index) {
            video.src = reels[index].video;
            audio.src = reels[index].audio;
            video.currentTime = 0;
            audio.currentTime = 0;
            video.play();
            audio.play().catch(() => {});
            isPlayed = true;
            updateButton();
        }

        function updateButton() {
            playButton.classList.toggle("active", isPlayed);
        }

        loadReel(currentReel);

        window.addEventListener("keydown", (e) => {
            if (e.key === "ArrowDown") {
                currentReel = (currentReel + 1) % reels.length;
                loadReel(currentReel);
            } else if (e.key === "ArrowUp") {
                currentReel =
                    (currentReel - 1 + reels.length) % reels.length;
                loadReel(currentReel);
            }
        });

        volumeIcon.addEventListener("click", () => {
            isMuted = !isMuted;
            audio.muted = isMuted;
            volumeIcon.classList.toggle("ri-volume-up-line", !isMuted);
            volumeIcon.classList.toggle("ri-volume-mute-line", isMuted);
        });

        function togglePlay() {
            if (video.paused) {
                video.play();
                audio.play();
                isPlayed = true;
            } else {
                video.pause();
                audio.pause();
                isPlayed = false;
            }
            updateButton();
        }

        video.addEventListener("click", togglePlay);
        playButton.addEventListener("click", togglePlay);
    }

    /* ===================== PROFILO ===================== */
    const photoPosts = document.querySelector(".photoPost");
    const videoPosts = document.querySelector(".videoPost");
    const photoBtn = document.querySelector(".posts .buttons .photos");
    const videoBtn = document.querySelector(".posts .buttons .videos");

    if (photoBtn && videoBtn && photoPosts && videoPosts) {
        photoBtn.addEventListener("click", () => {
            videoPosts.classList.add("disabled");
            photoPosts.classList.remove("disabled");
            photoBtn.classList.add("active");
            videoBtn.classList.remove("active");
        });

        videoBtn.addEventListener("click", () => {
            videoPosts.classList.remove("disabled");
            photoPosts.classList.add("disabled");
            videoBtn.classList.add("active");
            photoBtn.classList.remove("active");
        });
    }

    /* ===================== NEW POST ===================== */
    const postMedia = document.querySelector(".postMedia");
const postAudio = document.querySelector(".postAudio");
const uploadMediaBtn = document.querySelector(".uploadMedia");
const uploadAudioBtn = document.querySelector(".uploadAudio");
const choosenFileMedia = document.querySelector(".vids");
const choosenAudioMedia = document.querySelector(".audio");
const selectedAudio = document.querySelector(".selectAudio");

// Funzione per mostrare il file selezionato
function handleFileSelection(input, container) {
    input.addEventListener("change", () => {
        container.innerHTML = ""; // svuota container
        if (!input.files.length){
            selectedAudio.classList.remove("hidden");
            return;
        }

        const file = input.files[0];

         if (file.type.startsWith("image/")) {
            uploadAudioBtn.disabled = true;
            postAudio.disabled = true;
            postAudio.value = "";
            choosenAudioMedia.innerHTML = "";
            selectedAudio.classList.add("hidden");
        } else {
            postAudio.disabled = false;
            uploadAudioBtn.disabled = false;
            selectedAudio.classList.remove("hidden");
        }

        // Creiamo il box per mostrare il file
        const box = document.createElement("div");
        box.classList.add("mediaPicked");

        // Emoji in base al tipo
        const emoji = document.createElement("span");
        if (file.type.startsWith("image/")) emoji.textContent = "🏞️";
        else if (file.type.startsWith("video/")) emoji.textContent = "🎞️";
        else if (file.type.startsWith("audio/")) emoji.textContent = "🎵";

        // Nome file troncato
        const name = document.createElement("p");
        name.textContent = truncateFileName(file.name, 20);

        // Icona per cancellare
        const trash = document.createElement("i");
        trash.classList.add("ri-delete-bin-line");
        trash.addEventListener("click", () => {
            input.value = ""; 
            box.remove();   
            selectedAudio.classList.remove("hidden"); 
        });

        box.append(emoji, name, trash);
        container.appendChild(box);
    });
}

// Attiva la selezione file cliccando il pulsante
if (postMedia && choosenFileMedia) handleFileSelection(postMedia, choosenFileMedia);
if (postAudio && choosenAudioMedia) handleFileSelection(postAudio, choosenAudioMedia);

uploadMediaBtn?.addEventListener("click", () => postMedia.click());
uploadAudioBtn?.addEventListener("click", () => postAudio.click());

function truncateFileName(name, max) {
    return name.length > max ? name.slice(0, max - 3) + "..." : name;
}

//new friend

let card = document.querySelector(".card");
let idInput = document.querySelector(".containerCard .buttons .userIdInput");

let userInfo = {};
let currentPost = 0;
let buttons = document.querySelector(".containerCard .buttons");

const URLusers  = "../API/users.php";

async function getUsers() {
  const response = await fetch(URLusers);
  const user = await response.json();
  userInfo = { ...user };
  console.log(userInfo);
  uploadCurrentUser();
}

getUsers();

function uploadCurrentUser() {
  if (!userInfo || !userInfo.posts){
    buttons.querySelectorAll("button").forEach(button =>  {
        button.classList.add("hidden")
        button.disabled = true;
    });

    card.querySelector(".profile").classList.add("hidden");
    card.querySelector(".imgPost").src = "/imgs/emptyimg.png";



  }else{
    card.querySelector(".profileImg").src = userInfo.photoProfile;
    card.querySelector(".username").textContent = userInfo.username;
    idInput.value = userInfo.id;

    const lines = card.querySelector(".lines");
    lines.innerHTML = "";

    const nPost = userInfo.posts.length;

    for (let i = 0; i < nPost; i++) {
        const line = document.createElement("div");
        line.classList.add("line");

        if (i === currentPost) {
        line.classList.add("active");
        }

        lines.append(line);
    }

    if (nPost > 0) {
        card.querySelector(".imgPost").src =
        userInfo.posts[currentPost].mediaUrl;
    } else {
        card.querySelector(".imgPost").src = "/imgs/defaultPost.jpg";
    }
  }

  
}

card.addEventListener("click", (e) => {
  if (!userInfo.posts || userInfo.posts.length === 0) return;

  const nPost = userInfo.posts.length;
  const rect = card.getBoundingClientRect();
  const clickY = e.clientY - rect.top;

  if (clickY < rect.height / 2 && currentPost > 0) {
    currentPost--;
  } else if (clickY >= rect.height / 2 && currentPost < nPost - 1) {
    currentPost++;
  }

  uploadCurrentUser();
});

buttons.querySelectorAll("button").forEach(button => {
  button.addEventListener("click", () => {
    if (
      button.classList.contains("follow") ||
      button.classList.contains("unfollow")
    ) {
      currentPost = 0;
      uploadCurrentUser();
    }
  });
});












//new friend



});


