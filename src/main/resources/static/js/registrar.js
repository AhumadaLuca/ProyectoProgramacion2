$(document).ready(function(){
	
});

async function registrarUsuarios(){
	
	let datos={};
	datos.nombres=document.getElementById('nombres').value;
	datos.apellidos=document.getElementById('apellidos').value;
	datos.correo=document.getElementById('correo').value;
	datos.numeroTelCel=document.getElementById('numeroTelCel').value;
	datos.contrasena=document.getElementById('contraseña').value;
	
	let repetirContrasena=document.getElementById("repetircontraseña").value;
	if(repetirContrasena!=datos.contrasena){
		alert("La contraseña es incorrecta")
		return;
	}
	
	const request = await fetch('api/usuarios/registrar', {
			method : 'POST',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json'
			},
			body:JSON.stringify(datos)

		});
		alert("La cuenta fue creada con éxito");
		window.location.href='login.html';
}