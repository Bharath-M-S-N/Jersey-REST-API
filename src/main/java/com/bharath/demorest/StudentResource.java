package com.bharath.demorest;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("students")
public class StudentResource {
	
	StudentRepository repo = new StudentRepository();
	
	@GET
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public List<Student> getStudents() {
		
		System.out.println("getStudent() called..");
		
		return repo.getStudents();
	}
	
	@POST
	@Path("create")
	@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public Student createStudent(Student a) {
		System.out.print(a);
		repo.create(a);
		return a;
	}
	
	@GET
	@Path("get/{id}")
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public Student getStudent(@PathParam("id") int id) {
		return repo.getStudent(id);
	}
	
	@PUT
	@Path("update")
	@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public Student updateAlien(Student a) {
		System.out.println("Update method called");
		if (repo.getStudent(a.getId()).getId() == 0) {
			repo.create(a);
		} else {
			repo.update(a);
		}
		return a;
	}
	
	@DELETE
	@Path("delete/{id}")
	@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public Student deleteStudent(@PathParam("id") int id) {
		System.out.println("Delete : " + id);
		
		Student a = repo.getStudent(id);
		
		repo.delete(id);
		
		return a;
		
	}
}
