package com.example.ej2_tema4_pmdm

fun getTiendas(): List<Tienda>{
    return listOf(
        Tienda("Ayuntamiento", "San Juan de Dios", "Castañas", 36.529850, -6.292040, "Ayuntamiento de Cádiz.", false, R.drawable.ayunta),
        Tienda("Plaza de Mamá", "San Juan de Dios", "Almohadas y coches", 36.529340, -6.292700, "Plaza que vende almohadas a buen precio. Los coches no tanto.", true, R.drawable.plaza),
        Tienda("Catedral", "Plaza de la Catedral", "La Biblia", 36.527500, -6.294200, "La Catedral vende la Biblia a menos de 100€.", false, R.drawable.catedral),
        Tienda("La Caleta", "Balneario", "Fósiles", 36.529200, -6.300300, "El Centro de Arqueología vende fósiles antiguos.", false, R.drawable.caleta),
        Tienda("Puertas de Tierra", "Puertas de Tierra", "Muñecos de Cera", 36.525600, -6.287200, "El Museo de muñecos de Cera se vende ahora.", true, R.drawable.puertas),
        Tienda("Playa de Santa María del Mar", "Avenida de Andalucía", "Conchas y arena fina", 36.520900, -6.283800, "La playa que compite con la Caleta vende conchitas con arena.", false, R.drawable.playasanta),
    )
}