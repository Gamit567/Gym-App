import {  useNavigate } from 'react-router-dom';
import axios from "axios";
import { useState, useEffect } from "react";
import "./Dashboard.css"

function Dashboard() {
    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        name: '',
        surname: '',
        age: '',
        username: '',
    });
    const [MembershipData, setMembershipData] = useState({
        id: '',
        membershipType: '',
        length_days:'',
        days_end: '',


    });
    const [error, setError] = useState("");



    useEffect(() => {
        const load = async () => {
            const id = localStorage.getItem("id");
            if (!id) {
                setError("No customer ID found. Please sign in again.");
                return;
            }

            try {
                const response = await axios.get(
                    `http://localhost:8080/user/${id}`,
                    { withCredentials: true });
                setFormData(response.data);

                const m = await axios.get(
                    `http://localhost:8080/membership/byuser/${id}`,
                    { withCredentials: true });
                setMembershipData(m.data);
            } catch (err) {
                setError("Failed to load customer data.");
            }
        };

        load();
    }, []);
    return(
        <div>
            <title> gym membership</title>
            <h1> LOCAL GYM MAIN PAGE</h1>

            <div className='name'>
               hello {formData.name}
            </div>
            <div className='membership'>
                current membership type : {MembershipData.membershipType} <br/>
                date started: {MembershipData.length_days ?? "No Membership Active"} <br/>
                date ended: {MembershipData.days_end ?? "No Membership Active"}
            </div>

            <div className='login'>
                <button onClick={() => navigate("/changemembership")}> change membership</button>


            </div>
            <div className='return'>

                <button onClick={() => navigate("/")}> return</button>

            </div>

        </div>
    );

}

export default Dashboard;