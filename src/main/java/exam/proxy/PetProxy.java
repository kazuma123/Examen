package exam.proxy;

import exam.model.Pet;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class PetProxy {
    private final RestClient restClient;
    public PetProxy(RestClient petRestClient) {
        this.restClient = petRestClient;
    }
    public Pet getPetById(Long petId) {
        return restClient.get()
                .uri("/pet/{petId}", petId)
                .retrieve()
                .body(Pet.class);
    }
    public Pet addPet(Pet pet) {
        return restClient.post()
                .uri("/pet")
                .body(pet)
                .retrieve()
                .body(Pet.class);
    }
}