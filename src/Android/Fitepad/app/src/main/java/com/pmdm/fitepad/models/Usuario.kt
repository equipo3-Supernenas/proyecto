package com.pmdm.fitepad.models

//Clase de datos de los Usuarios
//Todos los usuarios tendran los siguientes campos
data class Usuario(
    override val id : Int,
    override val nombre : String,
    override val email : String,
    val telefono : Int? = null,
    val edad : Int? = null,
    val altura : Float? = null,
    val peso : Float? = null,
) : IUsuario
