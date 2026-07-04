package com.pucetec.exam2.entities

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity //tabla
@Table(name = "tickets")
data class Ticket(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val plate: String,

    @Column(nullable = false)
    val entryTime: LocalDateTime = LocalDateTime.now(),

    @Column(nullable = true)
    var exitTime: LocalDateTime? = null, //nulo hasta que el vehiculo sale

    @ManyToOne
    @JoinColumn(name = "parking_space_id", nullable = false)
    val parkingSpace: ParkingSpace //muchos tikets a un mismo sitio
)