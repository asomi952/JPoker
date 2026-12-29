import './App.css'
import {useState} from "react";
interface UserIdNameResponse {
    id: number,
    name: string
};

const [id,name] = useState<UserIdNameResponse[]>([])
function App() {

  return (
      <div><h1>Poker</h1></div>

  )
}

export default App
