async function getPlayersList(){
    const url = "http://localhost:8080/users";
    const list = document.getElementById("PlayerList");
    list.textContent = "";
    try{
        const response = await fetch(url,{
            method: "GET"
        });
        if(!response.ok){
            throw new Error('Response status: &{response.status}');
        }
        const result = await response.json();
        for(let value of result){
            let x = document.createElement("LI");
            x.textContent = value.name + value.id;
            list.append(x);
        }

    }catch (error){
        console.error(error.message);
    }
}


const button = document.getElementById("AddPlayerButton");
button.addEventListener("click", async (e) => {
    const url = "http://localhost:8080/users";
    const name = document.getElementById("fname").value;
    const money = Number(document.getElementById("fmoney").value);
    const userJson = JSON.stringify({name:name,money:money});
    console.log(name,money);
    try{
        const response = await fetch(url,{
            method:"POST",
            headers: {
                "Content-Type": "application/json",
            },
            body: userJson
        });
        await getPlayersList();
    }catch (error){
        console.error(error.message);
    }
})
