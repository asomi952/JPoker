const urlUsers = "/users";
const urlTables = "/tables";

const errorParagraph = document.getElementById("error-text");

getPlayersList();
getTablesList();

async function getPlayersList(){
    const list = document.getElementById("players-list");
    list.textContent = "";
    try{
        const response = await fetch(urlUsers,{
            method: "GET"
        });
        if(!response.ok){
            throw new Error(`Response status: ${response.status}`);
        }
        const result = await response.json();
        for(const playerData of result){
            const liText = document.createElement("LI");
            liText.textContent = `name: ${playerData.name}, id: ${playerData.id}`;
            list.append(liText);
        }

    }catch (error){
        console.error(error.message);
    }
}

const addPlayerButton = document.getElementById("add-player-button");
addPlayerButton.addEventListener("click", async () => {
    const name = document.getElementById("f-name").value;
    const money = Number(document.getElementById("f-money").value);
    const userJson = JSON.stringify({name,money});
    try{
        const response = await fetch(urlUsers,{
            method:"POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: userJson
        });
        if(!response.ok){
            throw new Error(`Response status: ${response.status}`);
        }
        await getPlayersList();
    }catch (error){
        console.error(error.message);
    }
})

const createTableButton = document.getElementById("create-table-button");
createTableButton.addEventListener("click", async ()=>{
    const playersIdListValue = document.getElementById("players-id-list").value;
    const playersIdList = playersIdListValue.split(",").map((stringValue)=>{
        return Number(stringValue);
    });
    const playersId = playersIdList;
    const bigBlind = Number(document.getElementById("big-blind").value);
    const smallBlind = Number(document.getElementById("small-blind").value);
    const indexOfDealer = Number(document.getElementById("index-of-dealer").value);

    try{

        const response = await fetch(urlTables,{
            method: "POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({playersId,bigBlind,smallBlind,indexOfDealer})
        })

        if(!response.ok){
            throw new Error(`Response status: ${response.status}`);
        }
        await getTablesList();
    }catch (error){
        console.error(error.message);
    }
})

async function getTablesList(){
    const tablesList = document.getElementById("tables-list");
    tablesList.textContent = "";

    try{
        const response = await fetch(urlTables,{
            method:"GET"
        });

        if(!response.ok){
            console.log(`Response status: ${response.status}`);
        }

        const result = await response.json();
        for(const pokerTableResponse of result){
            const {gameId, playersName, bigBlind, smallBlind, phase} = pokerTableResponse;
            const liText = document.createElement("LI");
            liText.textContent = `gameId: ${gameId}, players name: ${playersName}, big blind: ${bigBlind}, small blind: ${smallBlind}, phase: ${phase}`;
            tablesList.append(liText);
        }
    }catch(error){
        throw new Error(error.message);
    }

}