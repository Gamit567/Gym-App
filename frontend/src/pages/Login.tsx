import { useState } from "react";
import {  useNavigate } from 'react-router-dom';
import "./Login.css"


function Login() {
    const navigate = useNavigate();
    return (
        <div>
            <div className='title'> <h1> LOCAL GYM <br />login page</h1></div>

            <div className='credentials'>
                <div>
                    <label htmlFor="username: "> username: </label>
                    <input type="text" id = "username" name="username" />
                </div>
                <div>
                    <label htmlFor="password: ">password: </label>
                    <input type="text"  id="password" name="password" />
                </div>
            </div>

            <div className="login">
                <button>Login</button>
            </div>
            <div className="return">
                <button onClick={() => navigate("/")}>Return </button>
            </div>
            <div className="forgot">

                <button>Forgot Password</button>
            </div>

        </div>
    );
}

export default Login;