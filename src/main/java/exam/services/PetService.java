package exam.services;

import exam.model.Pet;
import exam.model.PetResponse;
import exam.proxy.PetProxy;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PetService implements PetServiceImpl{

    private static final Logger logger = LoggerFactory.getLogger(PetService.class);
    private final PetProxy petProxy;

    public PetService(PetProxy petProxy) {
        this.petProxy = petProxy;
    }

    @Override
    public Pet getPetById(Long id) {
        Pet pet = petProxy.getPetById(id);
        logger.info("Pet obtenido: {}", pet);
        return pet;
    }

    @Override
    public PetResponse addPet(Pet pet) {
        UUID uuid = UUID.randomUUID();

        PetResponse petResponse = new PetResponse();
        Pet pet1 = petProxy.addPet(pet);
        petResponse.setTranscationId(String.valueOf(uuid));
        petResponse.setName(pet1.getName());
        petResponse.setStatus(pet1.getStatus());
        petResponse.setDateCreated(LocalDateTime.now());

        logger.info("PetResponse: {}", petResponse);

        return petResponse;
    }
}
