import { useState } from "react";
import {  useNavigate } from 'react-router-dom';
import "./Login.css"
import axios from "axios";


function Login() {
    const navigate = useNavigate();
    /**
     * used to save the inputs from the input boxes
     */
    const [formData, setFormData] = useState({
        username: '',
        password:'',
    })
    const [error, setError] = useState("");
    /**
     * function to capture the inputs and save them using the const alreadt created
     * @param e
     */
    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setFormData((prev) => ({ ...prev, [name]: value }));
    };
    /**
     * this function uses the saved data and parses throigh the inputs to ceck for mistakes and attempts push to backend
     */
    const handleSave = async () =>{
        if (!formData.username || !formData.password) {
            setError("please enter all the details")
            return;
        }
        /**
         * try and except tries to connect to the backend server and send the login information to user controller
         * which will authenticate the user and return 200 ok or failure.
         * it also adds the user id to the local storage to be used in future pages
         */
        try {
            const response = await axios.post(
                "http://localhost:8080/user/login",
                formData,
                { withCredentials: true }
            );
            localStorage.setItem("id", String(response.data.id));
            navigate("/dashboard");
            navigate("/dashboard");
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