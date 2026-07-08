 export async function sendData(data) {
    try{
    await fetch("https://evaluation-service.affordmed.com/logs",{
        method:'POST',
        headers:{
            'content-Type':'application/json'
        },
        body:JSON.stringify(data)
    });
    }
    catch(error){
        console.error('Data Sending Failed:',eroor)
    }
    
 }