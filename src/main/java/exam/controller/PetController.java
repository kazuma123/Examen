package exam.controller;

import exam.model.Pet;
import exam.model.PetResponse;
import exam.services.PetServiceImpl;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/pet")
public class PetController {

    private final PetServiceImpl petService;

    public PetController(PetServiceImpl petService) {
        this.petService = petService;
    }

    @GetMapping("/{petId}")
    public Pet getPetById(@PathVariable Long petId) {
        return petService.getPetById(petId);
    }

    @PostMapping
    public PetResponse postPet(@RequestBody Pet pet) {
        return petService.addPet(pet);
    }
}