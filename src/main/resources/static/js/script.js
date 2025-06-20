let tournamentId = null
let stompClient = null
let currentSubscription = null

function initPage() {
    fetchTournaments()
}

function connect(tournamentId) {
    if (stompClient && stompClient.connected) {
        if (currentSubscription) {
            currentSubscription.unsubscribe()
        }
    }

    if (!stompClient || !stompClient.connected) {
        const socket = new SockJS('/ws-scoreboard')
        stompClient = Stomp.over(socket)
        stompClient.connect({}, () => subscribeToTournament(tournamentId))
    } else {
        subscribeToTournament(tournamentId)
    }
}

function subscribeToTournament(tournamentId) {
    currentSubscription = stompClient.subscribe(`/topic/results/${tournamentId}`, (message) => {
        const result = JSON.parse(message.body)
        updateFields(result)
    })
}

function selectRoom(tournament) {
    tournamentId = tournament.name
    document.getElementById("room-title").textContent = `Tournament ${tournamentId}`
    connect(tournamentId)
    createScoreboard(tournament.players, tournament.boulders)
    createLeaderboard(tournament.players, tournament.boulders)
    fetchScoreboard(tournamentId).then(results => {
        addResultPoints(tournament.players, tournament.boulders)
    })
}

window.onload = initPage