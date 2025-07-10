const host = window.location.host

function fetchTournaments() {
    fetch(`http://${host}/api/tournaments/getAll`)
        .then(res => res.json())
        .then(tournaments => createTournamentsSection(tournaments))
}

function fetchScoreboard(tournamentId) {
    return fetch(`http://${host}/api/scores/results/${tournamentId}`)
        .then(res => res.json())
        .then(results => {
            fillScoreboard(results)
            return results
        })
}

function fillScoreboard(results) {
    results.forEach(result => updateFields(result))
}

function createTournamentsSection(tournaments) {
    let tournamentsList = document.getElementById("room-list")
    tournaments.forEach(tournament => {
        const tournamentButton = document.createElement('button')
        tournamentButton.textContent = `${tournament.name}`
        tournamentButton.onclick = () => selectRoom(tournament)
        tournamentsList.appendChild(tournamentButton)
    })
}

function updateFields(result) {
    const playerName = result.playerName
    const boulderNumber = result.boulderNumber
    const topAttempts = document.getElementById(`top_attempts_${playerName}${boulderNumber}`)
    const zoneAttempts = document.getElementById(`zone_attempts_${playerName}${boulderNumber}`)
    const isZone = document.getElementById(`zone_done_${playerName}${boulderNumber}`)
    const isTop = document.getElementById(`top_done_${playerName}${boulderNumber}`)
    const playerPoints = document.getElementById(`points_${playerName}${boulderNumber}`)

    topAttempts.value = result.topAttempts
    zoneAttempts.value = result.zoneAttempts
    isZone.checked = result.zone
    isTop.checked = result.top
    playerPoints.innerText = result.points
    addSingleResultPoints(result)
}

function sendBoulderResult(player, boulder, topAttempts, zoneAttempts, isZone, isTop) {
    const resultDto = {
        zone: isZone,
        top: isTop,
        zoneAttempts: zoneAttempts,
        topAttempts: topAttempts,
        tournamentId: tournamentId,
        playerName: player,
        boulderNumber: boulder
    }
    stompClient.send(`/app/result/update/${tournamentId}`, {}, JSON.stringify(resultDto))
}

function createMiniTable(player, boulder) {
    const labels = ["top", "zone"]
    const table = document.createElement("table")
    table.className = "mini-table"

    const headerRow = document.createElement("tr")
    headerRow.appendChild(document.createElement("th"))
    headerRow.innerHTML += "<th class='mini-header-row'>Attempts</th><th class='mini-header-row'>Done</th>"
    table.appendChild(headerRow)

    labels.forEach(label => {
        const row = document.createElement("tr")

        const labelCell = document.createElement("td")
        labelCell.textContent = label
        labelCell.className = "mini-header-col"
        row.appendChild(labelCell)

        const inputCell = document.createElement("td")
        const input = document.createElement("input")
        input.type = "number"
        input.min = "0"
        input.defaultValue = "0"
        input.id = `${label}_attempts_${player}${boulder}`
        inputCell.appendChild(input)
        row.appendChild(inputCell)

        const checkboxCell = document.createElement("td")
        const checkbox = document.createElement("input")
        checkbox.type = "checkbox"
        checkbox.id = `${label}_done_${player}${boulder}`
        checkboxCell.appendChild(checkbox)
        row.appendChild(checkboxCell)

        table.appendChild(row)
    })

    const submitButton = document.createElement('button')
    submitButton.type = "submit"
    submitButton.textContent = "send"
    submitButton.onclick = () => {
        const topAttempts = document.getElementById(`top_attempts_${player}${boulder}`).value
        const zoneAttempts = document.getElementById(`zone_attempts_${player}${boulder}`).value
        const isZone = document.getElementById(`zone_done_${player}${boulder}`).checked
        const isTop = document.getElementById(`top_done_${player}${boulder}`).checked
        sendBoulderResult(player, boulder, topAttempts, zoneAttempts, isZone, isTop)
    }
    table.appendChild(submitButton)

    return table
}

function createScoreboard(players, boulders) {
    const container = document.getElementById("scoreboard-container")
    container.innerHTML = ""

    const table = document.createElement("table")

    const thead = document.createElement("thead")
    const headerRow = document.createElement("tr")
    headerRow.appendChild(document.createElement("th"))

    boulders.forEach(boulder => {
        const th = document.createElement("th")
        th.textContent = `Boulder ${boulder}`
        headerRow.appendChild(th)
    })

    thead.appendChild(headerRow)
    table.appendChild(thead)

    const tbody = document.createElement("tbody")

    players.forEach(player => {
        const row = document.createElement("tr")
        const playerCell = document.createElement("td")
        playerCell.textContent = `${player}`
        row.appendChild(playerCell)

        boulders.forEach(boulder => {
            const cell = document.createElement("td")
            cell.appendChild(createMiniTable(player, boulder))
            row.appendChild(cell)
        })

        tbody.appendChild(row)
    })

    table.appendChild(tbody)
    container.appendChild(table)
}

function createLeaderboard(players, boulders) {
    const container = document.getElementById("leaderboard-container")
    container.innerHTML = ""

    const table = document.createElement("table")

    const thead = document.createElement("thead")
    const headerRow = document.createElement("tr")
    headerRow.appendChild(document.createElement("th"))

    boulders.forEach(boulder => {
        const th = document.createElement("th")
        th.textContent = `Boulder ${boulder}`
        headerRow.appendChild(th)
    })

    const resultHeader = document.createElement("th")
    resultHeader.textContent = "Result"
    headerRow.appendChild(resultHeader)

    thead.appendChild(headerRow)
    table.appendChild(thead)

    const tbody = document.createElement("tbody")

    players.forEach(player => {
        const row = document.createElement("tr")
        const playerCell = document.createElement("td")
        playerCell.textContent = `${player}`
        row.appendChild(playerCell)

        boulders.forEach(boulder => {
            const cell = document.createElement("td")
            const pointsDiv = document.createElement("div")
            pointsDiv.id = `points_${player}${boulder}`
            pointsDiv.innerText = '0'
            cell.appendChild(pointsDiv)
            row.appendChild(cell)
        })

        const resultCell = document.createElement("td")
        resultCell.appendChild(createResultPointsDiv(player))
        row.appendChild(resultCell)

        tbody.appendChild(row)
    })

    table.appendChild(tbody)
    container.appendChild(table)
}

function createResultPointsDiv(player) {
    const resultPoints = document.createElement("div")
    resultPoints.id = `result_points_${player}`
    return resultPoints
}

function addResultPoints(players, boulders) {
    players.forEach(player => {
        const resultPoints = document.getElementById(`result_points_${player}`)
        let points = 0
        boulders.forEach(boulder => {
            const boulderPoints = document.getElementById(`points_${player}${boulder}`)
            const boulderPointsValue = boulderPoints.innerText
            points += parseFloat(boulderPointsValue)
        })
        resultPoints.innerText = points
    })
}

function addSingleResultPoints(result) {
    const resultPoints = document.getElementById(`result_points_${result.playerName}`)
    const currentPoints = parseFloat(resultPoints.innerText)
    resultPoints.innerText = currentPoints + parseFloat(result.points)
}