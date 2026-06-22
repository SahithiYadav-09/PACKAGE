import { useState } from 'react'
import './App.css'

import React from 'react';
import ReactDOM from 'react-dom/client';

import { BrowserRouter } from 'react-router-dom';
import { Routes, Route, useNavigate } from "react-router-dom";


import './App.css'
import FunTemp from'./Ftemp.jsx';

function User() {
  const [userId, setuserId] = useState('');
  const[ pwd ,setpwd]=useState('');

   const valid =
    pwd.length >= 8 &&
    pwd.length <= 16 &&
    /[A-Z]/.test(pwd) &&
    /[a-z]/.test(pwd) &&
    /[0-9]/.test(pwd) &&
    /[!@#$%^&*]/.test(pwd);
    const navigate = useNavigate(); // ← important

  const handleLogin = () => {
    // Here you can add validation if you want
    navigate("/rum");  // ← navigates to your upload page
  };

    

  return (
   <div>
        <h1 className="text-primary mb-4">CCS Recovery</h1>
        <br />
        


        <div className='mb-3'>
            <label>User ID</label>
            <br />

            <input type="text" placeholder="Enter User ID" onChange={(e)=> setuserId(e.target.value)}/>
          </div>
          <br />

        <div className='mb-3'>
            <label>Enter your password</label>
            <br />
            <input
              type="password"
              placeholder="Enter Password"
              onChange={(e) => setPwd(e.target.value)} />
              </div>
              <br/>

              <button onClick={handleLogin}>Login</button>
    


      </div>
  
 );
}



function App() {
  return (
    <Routes>
      <Route path="/" element={<User/>} />
      <Route path="/rum" element={<FunTemp/>} />
     
    </Routes>
  );
}
export default App;
/*
import { useState } from "react";
import { useNavigate } from "react-router-dom";

function User() {
  const [userId, setUserId] = useState("");
  const [pwd, setPwd] = useState("");

  const navigate = useNavigate(); // ← important

  const handleLogin = () => {
    // Here you can add validation if you want
    navigate("/upload");  // ← navigates to your upload page
  };

  return (
    <div>
      <h1>Login Page</h1>

      <label>User ID</label><br />
      <input type="text" onChange={(e) => setUserId(e.target.value)} />

      <br /><br />

      <label>Password</label><br />
      <input type="password" onChange={(e) => setPwd(e.target.value)} />

      <br /><br />

      <button onClick={handleLogin}>Login</button>
    </div>
  );
}

export default User;
*/
