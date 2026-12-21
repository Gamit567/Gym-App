import {  useNavigate } from 'react-router-dom';
import "./Home.css"

function Home() {
    const navigate = useNavigate();

    return (
        <div>
            <h1>WELCOME TO MY  LOCAL GYM WEBSITE</h1>

            <div className="text">
                <p>Welcome to Local gyms website made by jamal hassan, where you can</p>
                <ul>
                    <li>create an account,</li>
                    <li>login to a account</li>
                    <li>change account details</li>
                    <li>create a membership</li>
                    <li>manage said membership</li>
                </ul>
            </div>



            <div className="login">
                <button  onClick={() => navigate("/login")}>login</button>

            </div>
            <div className="signup">

                <button  onClick={() => navigate("/signup")}>sign up </button>
            </div>




        </div>
    );
}

export default Home;