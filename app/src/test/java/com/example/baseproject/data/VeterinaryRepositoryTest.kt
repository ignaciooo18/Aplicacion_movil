package com.example.baseproject.data

import com.example.baseproject.model.Veterinario
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot
import io.mockk.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class VeterinaryRepositoryTest {

    private lateinit var firestore: FirebaseFirestore
    private lateinit var collection: CollectionReference
    private lateinit var snapshot: QuerySnapshot
    private lateinit var repository: VeterinaryRepository

    @BeforeEach
    fun setUp() {
        firestore = mockk()
        collection = mockk()
        snapshot = mockk()

        every { firestore.collection("veterinarios") } returns collection
        every { collection.get().result } returns snapshot

        repository = VeterinaryRepository(firestore)
    }

    @Test
    fun `getVeterinarios returns list when firestore succeeds`() {
        val veterinarios = listOf(Veterinario("1", "Vet Uno", "Dirección"))

        every { snapshot.toObjects(Veterinario::class.java) } returns veterinarios

        val result = repository.getVeterinarios()

        assertEquals(1, result.size)
        assertEquals("Vet Uno", result[0].nombre)
    }

    @Test
    fun `getVeterinarios returns empty list when firestore fails`() {
        every { collection.get().result } throws Exception("Firestore Error")

        val result = repository.getVeterinarios()

        assertEquals(0, result.size)
    }
}
