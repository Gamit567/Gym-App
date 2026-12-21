import {  useNavigate } from 'react-router-dom';
import { useState, useEffect } from "react";
import "./Signup.css"
import axios from "axios";
function Signup(){
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        name: '',
        surname: '',
        age: '',
        username: '',
        password: '',
    });
    const [error, setError] = useState("");

    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setFormData((prev) => ({ ...prev, [name]: value }));
    };

    const handleSave = async () =>{
        if ( !formData.name|| !formData.surname || !formData.age || !formData.username || !formData.password) {
            setError("please enter all the details")
            return;
        }
        if (!/^\d+$/.test(formData.age)){
            setError("make sure age is a number")
            return;
        }

        if (formData.password.length < 10){
            setError("make sure password is atleast 10 letters")
            return;
        }


        try {
            await axios.post("http://localhost:8080/user/createuser", formData);
            navigate("/");
        } catch (err) {
            if (axios.isAxiosError(err)) {
                setError(err.response?.data?.message || "Signup failed.");
            }else {
                setError("Something went wrong.");
            }
        }
    }

    return(
        <div>
            <div className='title'> <h1> LOCAL GYM <br />CREATE AN ACCOUNT</h1> </div>
            <div className='credentials'>
                <div>
                    <label htmlFor="NAME: "> NAME: </label>
                    <input id = "name" name="name" type="text" value = {formData.name} onChange={handleChange}/>
                </div>
                <div>
                    <label htmlFor="SURNAME: "> SURNAME: </label>
                    <input id = "surname" name="surname" type="text" value = {formData.surname} onChange={handleChange}/>
                </div>
                <div>
                    <label htmlFor="AGE: ">AGE: </label>
                    <input id = "age" type="text" name="age" value = {formData.age} onChange={handleChange} />
                </div>
                <div>
                    <label htmlFor="username"> USERNAME: </label>
                    <input id = "username" type="text" name="username"  value = {formData.username} onChange={handleChange}/>
                </div>
                <div>
                    <label htmlFor="password">PASSWORD: </label>
                    <input id = "password" type="text" name="password" value = {formData.password} onChange={handleChange}/>
                </div>
                {error && <p className="error-message" role="alert">{error}</p>}
            </div>

            <div className="Create">
                <button onClick={() => handleSave()} >Create</button>
            </div>
            <div className="Return">
                <button onClick={() => navigate("/")}>Return </button>
            </div>
        </div>
    );

}
export default Signup;