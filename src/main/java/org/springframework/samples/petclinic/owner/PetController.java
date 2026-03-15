/*
 * Copyright 2012-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.springframework.samples.petclinic.owner;


import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Wick Dynex
 */
@RestController
@RequestMapping("/owners/{ownerId}")
class PetController {



	private final OwnerRepository owners;

	private final PetTypeRepository types;

	//constructor injection
	public PetController(OwnerRepository owners, PetTypeRepository types) {
		this.owners = owners;
		this.types = types;
	}
//Get all pet details
	@GetMapping("/pets")
	public List<Pet> show(@PathVariable("ownerId") int ownerId){
		Owner owner=owners.findById(ownerId).orElse(null);
		assert owner!=null;
		return owner.getPets();
	}
	//Get single pet details
	@GetMapping("/pets/{petId}")
	public Pet showOne(@PathVariable("ownerId") int ownerId,
							 @PathVariable("petId") int petId){
		Owner owner=owners.findById(ownerId).orElse(null);
		assert owner!=null;
		return owner.getPet(petId);
	}
//add new pet
@PostMapping("/pets")
public void addNewPet(@PathVariable("ownerId") int ownerId,
                      @RequestBody Pet pet){
	Owner owner=owners.findById(ownerId).orElse(null);
	assert owner != null;
	owner.addPet(pet);
	owners.save(owner);

}

   //update pet details
	@PutMapping("/pets/{petId}")
	public void update(@PathVariable("petId") int petId,
					   @PathVariable("ownerId") int ownerId,
					   @RequestBody Pet pet){
		Owner owner = owners.findById(ownerId).orElse(null);
		assert owner != null;
		Pet pt = owner.getPet(petId);
		pt.setName(pet.getName());
		pt.setType(pet.getType());
		pt.setBirthDate(pet.getBirthDate());
		owners.save(owner);
	}
	//delete a pet
	@DeleteMapping("/pets/{petId}")
	public void deletePet(@PathVariable("petId") int petId,
						  @PathVariable("ownerId") int ownerId){
		Owner owner = owners.findById(ownerId).orElse(null);
		assert owner != null;
		Pet pet = owner.getPet(petId);
		if(pet != null){
			owner.getPets().remove(pet);
			owners.save(owner);
		}
	}
}
