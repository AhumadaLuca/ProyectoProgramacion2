$(document).ready(function(){
	
});

async function iniciarSesion(){
	
	let datos={};
	
	datos.correo=document.getElementById("correoIngresar").value;
	datos.contrasena=document.getElementById("contraseñaIngresar").value;
	
	const request = await fetch('/api/login', {
			method : 'POST',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json'
			},
			body:JSON.stringify(datos)

		});
		
		const respuesta = await request.text();
		if(respuesta != 'ERROR: Credenciales inválidas'){
			
			localStorage.token=respuesta;
			localStorage.correo=datos.correo;
			
			window.location.href='usuarios.html';
		}else{
			alert("Las credenciales son incorrectas");
		}
}