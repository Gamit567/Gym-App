import {  useNavigate } from 'react-router-dom';
import axios from "axios";
import { useState, useEffect } from "react";
import "./Dashboard.css"

function Dashboard() {
    interface GymClass {
        id: number;
        name: string;
        capacity: number;
        start_date: string;
        finished: boolean | null;
    }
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
    const [classData, setClassData] = useState<GymClass[]>([]);

    const [error, setError] = useState("");
    const [showClasses, setShowClasses] = useState(false);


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
                const classes = await axios.get(
                    `http://localhost:8080/classes/all`,
                    { withCredentials: true });
                setClassData(classes.data);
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
            <div className = 'bookings'>
                <button>
                    classes booked:
                </button>
            </div>
            <div className="bookings">

                <button onClick={() => setShowClasses(true)}>
                    Classes Available
                </button>
            </div>


            <div className='login'>
                <button onClick={() => navigate("/changemembership")}> change membership</button>


            </div>
            <div className='return'>

                <button onClick={() => navigate("/")}> return</button>

            </div>
            {showClasses && (
                <div className="modal-background" onClick={() => setShowClasses(false)}>

                    <div className="modal-window" onClick={(e) => e.stopPropagation()}>

                        <button
                            className="modal-close"
                            onClick={() => setShowClasses(false)}
                        >
                            &times;
                        </button>

                        <h2>Available Classes</h2>

                        {classData
                            .filter(item => !item.finished)
                            .map(item => (
                                <div className="modal-class" key={item.id}>

                                    <h3>{item.name}</h3>

                                    <p>Capacity: {item.capacity}</p>

                                    <p>Start date: {item.start_date}</p>

                                    <button onClick={() => {
                                        console.log("Book class:", item.id);
                                    }}>
                                        Book
                                    </button>

                                </div>
                            ))}

                    </div>
                </div>
            )}
        </div>

    );

}

export default Dashboard;