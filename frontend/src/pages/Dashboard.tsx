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
    interface booked {
        id: number,
        User: string,
        classBooked: GymClass,
        active: boolean | null;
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
    const [bookingData, setBookingData] = useState<booked[]>([]);
    const [showBookings, setShowBookings] = useState(false);
    const [error, setError] = useState("");
    const [showClasses, setShowClasses] = useState(false);
    const loadBookings = async () => {
        try {
            const res = await axios.get(
                "http://localhost:8080/booking/all",
                { withCredentials: true });
            setBookingData(res.data);
        } catch (err) {
            console.error("Failed to load bookings:", err);
        }
    };
    const handleSave = async (classId: number) => {
        const userId = localStorage.getItem("id");

        try {
            const response = await axios.post(
                "http://localhost:8080/booking/create",
                {
                    user_id: Number(userId),
                    class_id: classId
                },
                { withCredentials: true }
            );

            alert("Booking successful!");
            await loadBookings();
        } catch (err) {
            if (axios.isAxiosError(err) && err.response?.status === 409) {
                alert("You've already booked this class.");
            } else {
                console.error("Booking error:", err);
                alert("Booking failed.");
            }
        }
    };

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
                const bookings = await axios.get(
                    `http://localhost:8080/booking/all`,
                    { withCredentials: true });
                setBookingData(bookings.data);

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
                <button onClick={() => setShowBookings(true)}>
                    Classes Booked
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
            {showBookings && (
                <div className="modal-background" onClick={() => setShowBookings(false)}>

                    <div className="modal-window" onClick={(e) => e.stopPropagation()}>

                        <button
                            className="modal-close"
                            onClick={() => setShowBookings(false)}
                        >
                            &times;
                        </button>

                        <h2>Available Classes</h2>

                        {bookingData

                            .map(item => (
                                <div className="modal-class" key={item.id}>

                                    <h3>{item.active}</h3>

                                    <p>Class: {item.classBooked?.name}</p>
                                    <p>Start date: {item.classBooked?.start_date}</p>




                                </div>
                            ))}

                    </div>
                </div>
            )}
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

                                    <button onClick={() => handleSave(item.id)}>Book</button>

                                </div>
                            ))}

                    </div>
                </div>
            )}
        </div>

    );

}

export default Dashboard;