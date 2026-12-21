import { useState } from "react";
import {  useNavigate } from 'react-router-dom';
import "./Login.css"
import axios from "axios";


function Login() {
    const navigate = useNavigate();

    const [formData, setFormData] = useState({
        username: '',
        password:'',
    })
    const [error, setError] = useState("");

    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setFormData((prev) => ({ ...prev, [name]: value }));
    };

    const handleSave = async () =>{
        if (!formData.username || !formData.password) {
            setError("please enter all the details")
            return;
        }

        try {
            const response = await axios.post("http://localhost:8080/user/login", formData);
            localStorage.setItem("id",response.data.id)
            navigate("/");
        } catch (err) {
            if (axios.isAxiosError(err)) {
                setError(err.response?.data?.message || "LOGIN failed.")
                return;
            }else {
                setError("Something went wrong.")
                return;
            }
        }
    }
    return (
        <div>
            <div className='title'> <h1> LOCAL GYM <br />login page</h1></div>

            <div className='credentials'>
                <div>
                    <label htmlFor="username: "> username: </label>
                    <input type="text" id = "username" name="username" value={formData.username} onChange={handleChange} />
                </div>
                <div>
                    <label htmlFor="password: ">password: </label>
                    <input type="text"  id="password" name="password"  value={formData.password} onChange={handleChange} />
                </div>
            </div>

            <div className="login">
                <button  onClick={() => handleSave()}>Login</button>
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