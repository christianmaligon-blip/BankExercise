const API_URL = "http://localhost:8080/api/students";
const API_URL_LOGIN = "http://localhost:8080/api/auth";

async function createStudent(studentData) {
    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            credentials: "include",
            body: JSON.stringify(studentData)
        });

        if(response.ok) {
            alert("Student created successfully!");
            resetForm();
            getAllStudents(); 
        }
        else {
            alert("Unable to create student.");
        }
    }
    catch (error) {
        console.error("Error creating student:", error);
    }
}

document.getElementById("studentForm").addEventListener("submit", function(e) {
    e.preventDefault();

    if(!validateStudentForm()) {
        return;
    }
    
    const id = document.getElementById("studentId").value;
    const studentData = {
        firstName: document.getElementById("firstName").value.trim(),
        lastName: document.getElementById("lastName").value.trim(),
        email: document.getElementById("email").value.trim()
    };

    if(id) {
        updateStudent(id, studentData);
    }
    else {
        createStudent(studentData);
    }
});

function resetForm() {
    document.getElementById("studentId").value = "";
    document.getElementById("studentForm").reset();

    const submitBtn = document.getElementById("submitBtn");
    submitBtn.textContent = "Add Student";
    submitBtn.style.backgroundColor = "#28a745"; // Reset to original color
}

async function getAllStudents() {
    try{
        const response = await fetch(API_URL, {
            credentials: "include"
        });
        if(!response.ok) throw new Error("Network response was not ok");

        const students = await response.json();
        const tableBody = document.getElementById("studentTableBody");
        tableBody.innerHTML = ""; 

        students.forEach(student => {
            const row = `
                <tr>
                    <td>${student.id}</td>
                    <td>${student.firstName}</td>
                    <td>${student.lastName}</td>
                    <td>${student.email}</td>
                    <td>
                        <button class="btn-edit" onclick="initializeStudentFormById(${student.id})">Edit</button>
                        <button class="btn-delete" onclick="deleteStudent(${student.id})">Delete</button>
                    </td>
                </tr>
            `;
            tableBody.innerHTML += row;
        });
    }
    catch(error) {
        console.error("Error fetching students:", error);
        alert("Failed to fetch students. Is your Spring Boot backend running?");
    }
}

document.addEventListener ("DOMContentLoaded", getAllStudents);

async function initializeStudentFormById(studentId) {
    try{
        const response = await fetch(`${API_URL}/${studentId}`, {
            credentials: "include"
        });
        if(!response.ok) throw new Error("Could not fetch student details");

        const student = await response.json();

        document.getElementById("studentId").value = student.id;
        document.getElementById("firstName").value = student.firstName;
        document.getElementById("lastName").value = student.lastName;
        document.getElementById("email").value = student.email;

        // button changes when edit button is triggered
        const submitBtn = document.getElementById("submitBtn");
        submitBtn.textContent = "Update";
        submitBtn.style.backgroundColor = "#007bff";

        // clear old error highlights when loading data into form
        clearValidationStyles();
    } 
    catch (error) {
        console.error("Error fetching student details:", error);
    }
}

async function updateStudent(id, studentData) {
    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(studentData),
            credentials: "include"
        });

        if(response.ok) {
            alert("Student updated successfully!");
            resetForm();
            getAllStudents();
        }
        else {
            alert("Error updating student.");
        }
    }
    catch (error) {
        console.error("Error updating student:", error);
    }
}

async function deleteStudent(studentId) { 
    if (confirm("Are you sure you want to delete this student?")) {
        try {
            const response = await fetch(`${API_URL}/${studentId}`, {
                method: "DELETE"
            });
            if (!response.ok) throw new Error("Could not delete student");

            // Remove the row from the table
            const row = document.querySelector(`tr[data-id="${studentId}"]`);
            if (row) {
                row.remove();
            }
        } catch (error) {
            console.error("Error deleting student:", error);
            alert("Failed to delete student.");
        }
    }
}

async function deleteStudent(id) {
    if (confirm("Are you sure you want to delete this student?")) {
        try {
            const response = await fetch(`${API_URL}/${id}`, {
                method: "DELETE",
                credentials: "include"
            });
            
            if (response.ok) {
                const message = await response.text();
                alert(message);
                getAllStudents(); 
            }
            else {
                alert("Error deleting student.");
            }
        } catch (error) {
            console.error("Error deleting student:", error);
        }
    }
}

async function logoutUser() {
    if(confirm("Are you sure you want to logout?")) {
        try {
            await fetch(`${API_URL_LOGIN}/logout`, {
                method: "POST",
                credentials: "include"
            });

            document.getElementById("studentTableBody").innerHTML = "";
            
            resetForm();
            
            alert("Logged out successfully!");

            window.location.href = "login.html";
        }
        catch(error) {
            console.error("Logout error:", error);
        }
    }
}