/*console.log("contacts.jss");
//const baseUrl= "http://localhost:8081";
const baseUrl= "http://cmapp.ap-south-1.elasticbeanstalk.com";

const viewContactModal = document.getElementById("viewModal");

// options with default values
const options = {
	placement: 'bottom-right',
	backdrop: 'dynamic',
	backdropClasses:
		'bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40',
	closable: true,
	onHide: () => {
		console.log('modal is hidden');
	},
	onShow: () => {
		console.log('modal is shown');
	},
	onToggle: () => {
		console.log('modal has been toggled');
	},
};

// instance options object
const instanceOptions = {
	id: 'viewModal',
	override: true
};


const contactModal = new Modal(viewContactModal, options, instanceOptions);

function openContactModal(){
	contactModal.show();
}

async function loadContactData(id) {
	console.log(id);

	fetch(`http://localhost:8081/api/contact/${id}`)
	.then( async (response) =>{
		const data = await response.json();
		console.log(data);
		return data;
		})
		


	const data = await (await fetch(`${baseUrl}/api/contact/${id}`))
		.json();

	console.log("Fetched Data:", data);

	// 1. Populate standard text fields
	document.getElementById("contactName").innerText = data.name || "N/A";
	const emailElement = document.getElementById("contactEmail");
	emailElement.innerText = data.email || "N/A";
	emailElement.href = data.email ? "mailto:" + data.email : "#";

	const phoneElement = document.getElementById("contactPhone");
	phoneElement.innerText = data.phoneNo || "N/A";
	phoneElement.href = data.phoneNo ? "tel:" + data.phoneNo : "#";
	document.getElementById("contactAddress").innerText = data.address || "N/A";
	document.getElementById("contactDescription").innerText = data.description || "No description provided.";

	// 2. Populate Website Link as an <a> tag 
	const webElement = document.getElementById("contactWeb");
	if (data.webLink) {
		webElement.innerHTML = `<a href="${data.webLink}" target="_blank" class="text-indigo-400 hover:text-indigo-300 hover:underline transition-colors duration-200">${data.webLink}</a>`;
	} else {
		webElement.innerText = "N/A";
	}

	// 3. Populate LinkedIn Link as an <a> tag 
	const linkedInElement = document.getElementById("contactLinkedIn");
	if (data.linkedInLink) {
		linkedInElement.innerHTML = `<a href="${data.linkedInLink}" target="_blank" class="text-indigo-400 hover:text-indigo-300 hover:underline transition-colors duration-200">${data.linkedInLink}</a>`;
	} else {
		linkedInElement.innerText = "N/A";
	}

	// 4. Populate the profile picture 
	const picElement = document.getElementById("contactPic");
	if (data.pic) {
		picElement.src = data.pic;
	} else {
		picElement.src = "https://stock.adobe.com/search?k=default+profile";
	}

	// 5. Handle the Favorite star icon 
	const favElement = document.getElementById("contactFav");
	if (data.fav) {
		favElement.innerHTML = '<i class="fas fa-star"></i> Favorite';
		favElement.className = 'text-yellow-400';
	} else {
		favElement.innerHTML = '<i class="far fa-star"></i> Not Favorite';
		favElement.className = 'text-gray-400';
	}
	
	
	// NEW CODE: Update the Edit and Delete buttons dynamically
	const updateBtn = document.getElementById("btnUpdateContact");
	if (updateBtn) {
	    updateBtn.href = `${baseUrl}/user/contacts/view/${id}`;
	}

	const deleteBtn = document.getElementById("btnDeleteContact");
	if (deleteBtn) {
	    // BUG IS HERE: deleteBtn.setAttribute("onclick", `deleteContact(${id})`);
	    
	    // FIX: Wrap ${id} in single quotes
	    deleteBtn.setAttribute("onclick", `deleteContact('${id}')`);
	}
	// 6. Open the modal 
	openViewModal();

}


function deleteContact(id) {
    // Trigger a SweetAlert confirmation dialog
    Swal.fire({
        title: "Do you want to Delete the Contact?",
        icon: "warning",
        showCancelButton: true,
        confirmButtonText: "Delete",
    }).then((result) => {
        // If the user confirms, redirect to the delete URL
        if (result.isConfirmed) {
            const url = `${baseUrl}/user/contacts/delete/` + id;
            Swal.fire("Deleted!", "", "success");
            window.location.replace(url);
        }
    });
}


function showprint( email){
	console.log("email is ======"+ email);
}
*/




///////////////////////////////////////////////






console.log("contacts.js loaded");
//const baseUrl= "http://localhost:8081";
//const baseUrl = "http://cmapp.ap-south-1.elasticbeanstalk.com";
const baseUrl = "https://www.cmapp.space";

// options with default values
const options = {
	placement: 'bottom-right',
	backdrop: 'dynamic',
	backdropClasses: 'bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40',
	closable: true,
	onHide: () => {
		console.log('modal is hidden');
	},
	onShow: () => {
		console.log('modal is shown');
	},
	onToggle: () => {
		console.log('modal has been toggled');
	},
};

// instance options object
const instanceOptions = {
	id: 'viewModal',
	override: true
};

async function loadContactData(id) {
	console.log("Loading data for contact ID:", id);

	let data;
	try {
		//const response = await fetch(`${baseUrl}/api/contact/${id}`, 
			const response = await fetch(`/api/contact/${id}`,
			{
		    credentials: 'include' // This is the critical missing piece
		});

		if (!response.ok) {
			throw new Error(`Server returned status: ${response.status}`);
		}

		data = await response.json();
		console.log("Fetched Data:", data);

	} catch (error) {
		console.error("Failed to load contact data:", error);
		// Show a user-friendly error message if fetch fails
		Swal.fire({
			title: "Error",
			text: "Could not load contact details.",
			icon: "error"
		});
		return; // Stop execution so the modal doesn't open with empty data
	}

	// 1. Populate standard text fields
	document.getElementById("contactName").innerText = data.name || "N/A";

	const emailElement = document.getElementById("contactEmail");
	emailElement.innerText = data.email || "N/A";
	emailElement.href = data.email ? "mailto:" + data.email : "#";

	const phoneElement = document.getElementById("contactPhone");
	phoneElement.innerText = data.phoneNo || "N/A";
	phoneElement.href = data.phoneNo ? "tel:" + data.phoneNo : "#";

	document.getElementById("contactAddress").innerText = data.address || "N/A";
	document.getElementById("contactDescription").innerText = data.description || "No description provided.";

	// 2. Populate Website Link as an <a> tag 
	const webElement = document.getElementById("contactWeb");
	if (data.webLink) {
		webElement.innerHTML = `<a href="${data.webLink}" target="_blank" class="text-indigo-400 hover:text-indigo-300 hover:underline transition-colors duration-200">${data.webLink}</a>`;
	} else {
		webElement.innerText = "N/A";
	}

	// 3. Populate LinkedIn Link as an <a> tag 
	const linkedInElement = document.getElementById("contactLinkedIn");
	if (data.linkedInLink) {
		linkedInElement.innerHTML = `<a href="${data.linkedInLink}" target="_blank" class="text-indigo-400 hover:text-indigo-300 hover:underline transition-colors duration-200">${data.linkedInLink}</a>`;
	} else {
		linkedInElement.innerText = "N/A";
	}

	// 4. Populate the profile picture 
	const picElement = document.getElementById("contactPic");
	if (data.pic) {
		picElement.src = data.pic;
	} else {
		// Pointing to a direct image file instead of an HTML search page
		picElement.src = "https://cdn.pixabay.com/photo/2015/10/05/22/37/blank-profile-picture-973460_960_720.png";
	}

	// 5. Handle the Favorite star icon 
	const favElement = document.getElementById("contactFav");
	if (data.fav) {
		favElement.innerHTML = '<i class="fas fa-star"></i> Favorite';
		favElement.className = 'text-yellow-400';
	} else {
		favElement.innerHTML = '<i class="far fa-star"></i> Not Favorite';
		favElement.className = 'text-gray-400';
	}

	// 6. Update the Edit and Delete buttons dynamically
    const updateBtn = document.getElementById("btnUpdateContact");
    if (updateBtn) {
        //updateBtn.href = `${baseUrl}/user/contacts/view/${id}`;
		updateBtn.href = `/user/contacts/view/${id}`;
    }

    const deleteBtn = document.getElementById("btnDeleteContact");
    if (deleteBtn) {
        deleteBtn.setAttribute("onclick", `deleteContact('${id}')`);
    }

	// 7. Safely initialize and open the modal
	    const viewContactModal = document.getElementById("viewModal");
	    if (!viewContactModal) {
	        console.error("Could not find the modal with id='viewModal' in your HTML!");
	        Swal.fire("UI Error", "Modal element missing from HTML.", "error");
	        return;
	    }

	    // Initialize the modal ONLY if it hasn't been initialized yet to prevent duplicate backdrops
	    if (!window.contactModalInstance) {
	        window.contactModalInstance = new Modal(viewContactModal, options, instanceOptions);
	    }
	    
	    // Use Flowbite to show the modal
	    window.contactModalInstance.show();
}


// Create a global function to let Flowbite handle the closing process
window.closeViewModal = function() {
    if (window.contactModalInstance) {
        window.contactModalInstance.hide();
    }
}



function deleteContact(id) {
	// Trigger a SweetAlert confirmation dialog
	Swal.fire({
		title: "Do you want to Delete the Contact?",
		icon: "warning",
		showCancelButton: true,
		confirmButtonText: "Delete",
	}).then((result) => {
		// If the user confirms, redirect to the delete URL
		if (result.isConfirmed) {
			//const url = `${baseUrl}/user/contacts/delete/` + id;
			const url = `/user/contacts/delete/` + id;
			Swal.fire("Deleted!", "", "success");
			window.location.replace(url);
		}
	});
}