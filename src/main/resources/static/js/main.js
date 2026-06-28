// Main Frontend Logic for Fake News Detector

document.addEventListener('DOMContentLoaded', () => {
    // 1. SVG Circular Gauge Animation (if on result page)
    const circle = document.querySelector('.progress-ring__circle');
    if (circle) {
        const radius = circle.r.baseVal.value;
        const circumference = radius * 2 * Math.PI;

        circle.style.strokeDasharray = `${circumference} ${circumference}`;
        circle.style.strokeDashoffset = circumference;

        const scoreElement = document.getElementById('risk-score-value');
        if (scoreElement) {
            const score = parseInt(scoreElement.innerText, 10);
            
            // Set color based on score
            if (score <= 39) {
                circle.style.stroke = "#10b981"; // Emerald
            } else if (score <= 69) {
                circle.style.stroke = "#f59e0b"; // Amber
            } else {
                circle.style.stroke = "#ef4444"; // Crimson
            }

            // Animate offset
            const offset = circumference - (score / 100) * circumference;
            setTimeout(() => {
                circle.style.strokeDashoffset = offset;
            }, 100);
        }
    }
});

// 2. Demo Loader for Viva Presentations
function loadDemo(type) {
    const titleInput = document.getElementById('title');
    const contentInput = document.getElementById('content');
    const sourceInput = document.getElementById('trustedSource');
    const journalistInput = document.getElementById('journalistName');
    const dateInput = document.getElementById('publicationDate');
    const urlInput = document.getElementById('url');

    if (!titleInput || !contentInput) return;

    if (type === 'real') {
        titleInput.value = "Indian Space Research Organisation Launches Advanced Meteorological Satellite Successfully";
        contentInput.value = "According to the official statement from ISRO, the satellite was launched from the Satish Dhawan Space Centre in Sriharikota on Monday. The mission representative confirmed that all payloads are functioning normally in orbit. Scientists stated that this satellite will enhance weather forecasting capabilities significantly.";
        if (sourceInput) sourceInput.value = "The Hindu";
        if (journalistInput) journalistInput.value = "Dr. Amit Sharma";
        if (dateInput) dateInput.value = "2026-06-28";
        if (urlInput) urlInput.value = "https://www.thehindu.com/scitech/isro-satellite-launch";
    } else if (type === 'fake') {
        titleInput.value = "BREAKING!! YOU WON'T BELIEVE WHAT THE GOVERNMENT IS HIDING FROM YOU!!! SHARE BEFORE DELETED!!! 🚨🚨";
        contentInput.value = "100% True!! Doctors hate this! Exclusive leak reveals a miracle cure secret formula that is hidden from public. Forward immediately! They are trying to suppress the truth. Government is hiding this so pharmaceutical companies can make billions. Doctors are shocked!";
        if (sourceInput) sourceInput.value = "";
        if (journalistInput) journalistInput.value = "";
        if (dateInput) dateInput.value = "";
        if (urlInput) urlInput.value = "";
    } else if (type === 'suspicious') {
        titleInput.value = "Urgent warning! A miracle vaccine has been discovered in a private lab";
        contentInput.value = "Breaking!! A secret formula for the virus cure was leaked online by an anonymous source. It is claimed that this is 100% True and people should share this before deleted. However, no official confirmation has been received yet.";
        if (sourceInput) sourceInput.value = "Manas Daily News"; // Unverified source
        if (journalistInput) journalistInput.value = "John Doe";
        if (dateInput) dateInput.value = "Today";
        if (urlInput) urlInput.value = "http://unknownblog.com/leak-cure";
    }
}
