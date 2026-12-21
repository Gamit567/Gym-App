import {  useNavigate } from 'react-router-dom';
import { useState, useEffect } from "react";
import "./Signup.css"

function Signup(){
    const navigate = useNavigate();
    return(
        <div>
            <div className='title'> <h1> LOCAL GYM <br />CREATE AN ACCOUNT</h1> </div>
            <div className='credentials'>
                <div>
                    <label htmlFor="NAME: "> NAME: </label>
                    <input id = "name" name="name" type="text"  />
                </div>
                <div>
                    <label htmlFor="AGE: ">AGE: </label>
                    <input id = "age" type="text" name="age" />
                </div>
                <div>
                    <label htmlFor="username"> USERNAME: </label>
                    <input id = "username" type="text" name="username" />
                </div>
                <div>
                    <label htmlFor="password">PASSWORD: </label>
                    <input id = "password" type="text" name="password"/>
                </div>
                <div>
                    <label htmlFor="password">RE-ENTER  PASSWORD: </label>
                    <input id = "password" type="text" name="password"/>
                </div>
            </div>

            <div className="Create">
                <button>Create</button>
            </div>
            <div className="Return">
                <button onClick={() => navigate("/")}>Return </button>
            </div>
        </div>
    );

}
export default Signup;