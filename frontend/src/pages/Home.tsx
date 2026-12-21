import {  useNavigate } from 'react-router-dom';
import "./Home.css"

function Home() {
    const navigate = useNavigate();

    return (
        <div>
            <h1>WELCOME TO MY  LOCAL GYM WEBSITE</h1>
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
                <button>login</button>

            </div>
            <div className="signup">

                <button  onClick={() => navigate("/signup")}>sign up </button>
            </div>
            <div className="forgot">

                <button>Forgot Password</button>
            </div>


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
        </div>
    );
}

export default Home;