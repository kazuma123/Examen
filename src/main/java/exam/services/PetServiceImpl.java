package exam.services;

import exam.model.Pet;
import exam.model.PetResponse;

public interface PetServiceImpl {

    Pet getPetById(Long id);

    PetResponse addPet(Pet pet);
}
