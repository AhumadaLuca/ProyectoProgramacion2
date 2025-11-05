// Call the dataTables jQuery plugin
document.addEventListener("DOMContentLoaded", function() {
	cargarUsuarios()
  $('#usuarios').DataTable();
});

async function cargarUsuarios(){
	
		const request = await fetch('api/usuarios/cargar', {
			method : 'GET',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json',
				'Authorization': localStorage.token
			},

		});
		const usuarios = await request.json();
		console.log(usuarios);
		let listadoHTML ='';
		
 for(let usuario of usuarios){
	 let usuarioHtml=`
	 <tr>
                                            <td>${usuario.id}</td>
                                            <td>${usuario.nombres} ${usuario.apellidos}</td>
                                            <td>${usuario.correo}</td>
                                            <td>${usuario.numeroTelCel}</td>
                                            <td>
												<a href="#" onclick="eliminarUsuario(${usuario.id})" class="btn btn-danger btn-circle btn-sm">
                                        			<i class="fas fa-trash"></i>
                                    			</a>
											</td>
                                        </tr>
	 `;
	 listadoHTML+=usuarioHtml;
 }
 document.querySelector('#usuarios tbody').innerHTML=listadoHTML;
}
async function eliminarUsuario(id){
	
	if(!confirm('Desea eliminar usuario?')){
		return;
	}
	const request = await fetch(`/api/usuarios/eliminar/${id}`,{
		method : 'DELETE',
			headers: {
				'Accept': 'application/json',
				'Content-Type': 'application/json',
				'Authorization': localStorage.token
			},
	});
	location.reload();
}