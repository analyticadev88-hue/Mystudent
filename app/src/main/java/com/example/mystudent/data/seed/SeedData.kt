package com.example.mystudent.data.seed

import com.example.mystudent.data.entities.Listing
import com.example.mystudent.data.entities.Student

object SeedData {

    val maleNames = listOf(
        "Kabelo", "Thabo", "Neo", "Thato", "Lesego", "Katlego", "Tumelo", "Boitumelo",
        "Oarabile", "Tshepo", "Kealeboga", "Mpho", "Tshiamo", "Resego", "Gomotsegang",
        "Kagiso", "Tshegofatso", "Onalenna", "Amogelang", "Karabo", "Dineo", "Leatile",
        "Masego", "Bokamoso", "Tumediso"
    )

    val femaleNames = listOf(
        "Refilwe", "Botshelo", "Lorato", "Tlhalefo", "Malebogo", "Gaone", "Dimpho",
        "Bonang", "Tsholofelo", "Palesa", "Lesedi", "Bontle", "Dineo", "Keneilwe",
        "Tumediso", "Gofaone", "Leungo", "Tsholofelo", "Masego", "Bokamoso",
        "Keneilwe", "Ontiretse", "Warona", "Gosego", "Resego"
    )

    val surnames = listOf(
        "Molefe", "Modise", "Kgosi", "Seleka", "Tladi", "Mooketsi", "Motsumi",
        "Ramotswa", "Kgafela", "Mmereki", "Ditsele", "Phuthego", "Mabiletsa",
        "Gabotlale", "Sebone", "Mothibi", "Montsho", "Mothupi", "Motswagole",
        "Moroka", "Kebonemodisa", "Seitshiro", "Tlhong", "Gabanakgosi", "Mokalake"
    )

    val programs = listOf(
        "BSc Computer Science", "BSc Information Systems", "BCom Accounting", "BBA",
        "Diploma in IT", "BSc Software Engineering", "BSc Cyber Security",
        "BCom Finance", "BSc Data Science", "BSc Networking"
    )

    val locations = listOf(
        "Block 3", "Block 5", "Block 6", "Block 8", "Block 10", "Tlokweng",
        "Broadhurst", "Phase 2", "Phase 4", "Gaborone West", "Gaborone North",
        "Village", "Main Mall area", "Tsholofelo", "Sebele"
    )

    val types = listOf("Single Room", "Shared Room", "Apartment", "Studio", "Hostel")

    val amenitiesList = listOf(
        "WiFi", "Parking", "Security Guard", "Furnished", "Kitchen Access",
        "Laundry", "Gym", "Air Conditioning", "Study Desk", "Wardrobe",
        "En-suite Bathroom", "Swimming Pool", "Backup Power", "Water Tank"
    )

    val landlords = listOf(
        Triple("Mr. Kgosi Molefe", "+267 71 234 567", "kgosi@block3rentals.co.bw"),
        Triple("Mrs. Refilwe Tladi", "+267 72 345 678", "refilwe@tlokwengprops.co.bw"),
        Triple("Mr. Thabo Seleka", "+267 73 456 789", "thabo@campushousing.co.bw"),
        Triple("Mrs. Gaone Mooketsi", "+267 74 567 890", "gaone@gwestapts.co.bw"),
        Triple("Mr. Kabelo Ramotswa", "+267 75 678 901", "kabelo@studenthostels.co.bw")
    )

    val imageUrls = listOf(
        "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=400",
        "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?w=400",
        "https://images.unsplash.com/photo-1493809842364-78817add7ffb?w=400",
        "https://images.unsplash.com/photo-1502005229762-cf1b2da7c5d6?w=400",
        "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?w=400",
        "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?w=400",
        "https://images.unsplash.com/photo-1524758631624-e2822e304c36?w=400",
        "https://images.unsplash.com/photo-1484154218962-a1c002085d2f?w=400",
        "https://images.unsplash.com/photo-1505691938895-1758d7feb511?w=400",
        "https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?w=400"
    )

    fun generateStudents(): List<Student> {
        val students = mutableListOf<Student>()
        val allFirstNames = maleNames + femaleNames
        for (i in 1..50) {
            val firstName = allFirstNames[(i - 1) % allFirstNames.size]
            val lastName = surnames[(i - 1) % surnames.size]
            val program = programs[(i - 1) % programs.size]
            students.add(
                Student(
                    studentId = "BAC2023${String.format("%03d", i)}",
                    firstName = firstName,
                    lastName = lastName,
                    email = "${firstName.lowercase()}.${lastName.lowercase()}$i@bac.ac.bw",
                    password = hashPassword("password123"),
                    phone = "+267 ${70 + (i % 10)} ${String.format("%03d", (i * 7) % 1000)} ${String.format("%03d", (i * 13) % 1000)}",
                    program = program,
                    yearOfStudy = ((i - 1) % 4) + 1,
                    role = "student"
                )
            )
        }
        return students
    }

    fun generateListings(): List<Listing> {
        val listings = mutableListOf<Listing>()
        val typeCounts = mapOf("Single Room" to 15, "Shared Room" to 10, "Apartment" to 10, "Studio" to 8, "Hostel" to 7)
        var idCounter = 1

        typeCounts.forEach { (type, count) ->
            repeat(count) {
                val landlord = landlords[idCounter % landlords.size]
                val location = locations[idCounter % locations.size]
                val price = 800.0 + ((idCounter * 73) % 3701)
                val deposit = 500.0 + ((idCounter * 47) % 2501)
                val amenityCount = 3 + (idCounter % 5)
                val selectedAmenities = (0 until amenityCount).map { idx -> amenitiesList[(idCounter + idx) % amenitiesList.size] }
                val availability = System.currentTimeMillis() + (idCounter * 86400000L)

                listings.add(
                    Listing(
                        title = "$type in $location ${if (idCounter > 1) "#${idCounter}" else ""}".trim(),
                        description = "Beautiful $type located in $location. Perfect for BAC students. Features ${selectedAmenities.joinToString(", ")}. Close to campus and public transport.",
                        price = price,
                        depositAmount = deposit,
                        location = location,
                        type = type,
                        amenities = selectedAmenities.joinToString(","),
                        availabilityDate = availability,
                        imageUrl = imageUrls[idCounter % imageUrls.size],
                        landlordName = landlord.first,
                        landlordPhone = landlord.second,
                        landlordEmail = landlord.third,
                        status = "available",
                        distanceToCampus = 0.5 + ((idCounter * 13) % 100) / 10.0
                    )
                )
                idCounter++
            }
        }
        return listings
    }

    private fun hashPassword(password: String): String {
        return password.hashCode().toString()
    }
}
