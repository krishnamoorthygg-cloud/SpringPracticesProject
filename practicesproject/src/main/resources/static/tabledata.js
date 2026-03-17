function show()
{
	fetch("http://localhost:8080/employee")
	.then((response)=>response.json())
	.then((data)=>{
		
		const table=document.getElementById("table");
		
		data.forEach(datas=>{
			let row=`
			<tr>
			<td>${datas.id}</td>
			<td>${datas.name}</td>
			<td>${datas.loc}</td>
			</tr>
			
			`;
			table.innerHTML+=row;
			
		});
		
	})
}