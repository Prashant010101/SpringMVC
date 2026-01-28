document.addEventListener("DOMContentLoaded", function () {
    console.log("dashboard.js loaded ✅");

    const flashMessage = document.getElementById("flashMessage");
    console.log("flashMessage element:", flashMessage);

    if (flashMessage) {
        setTimeout(() => {
            flashMessage.style.display = "none";
            console.log("flashMessage hidden ✅");
        }, 3000);
    }
});
