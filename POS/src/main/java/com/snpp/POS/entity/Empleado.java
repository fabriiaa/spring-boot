package com.snpp.POS.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Empleado {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@Column(nullable = false, length = 60)
private String nombre;
@Column(nullable = false, length = 60)
private String apellido;
@Column(nullable = false, length = 40)
private String cargo;
@Column(nullable = false, precision = 10, scale = 2)
private BigDecimal salario;
@Column(nullable = false)
private LocalDate fechaContratacion;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getNombre() {
	return nombre;
}
public void setNombre(String nombre) {
	this.nombre = nombre;
}
public String getApellido() {
	return apellido;
}
public void setApellido(String apellido) {
	this.apellido = apellido;
}
public String getCargo() {
	return cargo;
}
public void setCargo(String cargo) {
	this.cargo = cargo;
}
public BigDecimal getSalario() {
	return salario;
}
public void setSalario(BigDecimal salario) {
	this.salario = salario;
}
public LocalDate getFechaContratacion() {
	return fechaContratacion;
}
public void setFechaContratacion(LocalDate fechaContratacion) {
	this.fechaContratacion = fechaContratacion;
}
}
