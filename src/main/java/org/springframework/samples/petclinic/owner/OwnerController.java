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

import java.util.List;
import org.springframework.web.bind.annotation.*;

/**
 * @author Juergen Hoeller
 * @author Ken Krebs
 * @author Arjen Poutsma
 * @author Michael Isvy
 * @author Wick Dynex
 */
@RestController
class OwnerController {
	private final OwnerRepository owners;
	//constructor injection
	public OwnerController(OwnerRepository owners) {
		this.owners = owners;
	}
	//Get all owners
	@GetMapping("/owners")
	public List<Owner> getAllOwners(){
		return owners.findAll();
	}
	//Get specific owner
	@GetMapping("/owners/{ownerId}")
	public Owner getSpecificOwner(@PathVariable("ownerId") int ownerId){
		return owners.findById(ownerId).orElse(null);
	}
	//add new Owner
	@PostMapping("/owners")
	public void addNewOwner(@RequestBody Owner owner){
		owners.save(owner);
	}
	//delete owner
	@DeleteMapping("/owners/{ownerId}")
	public void deleteOwner(@PathVariable("ownerId") int ownerId){
		owners.deleteById(ownerId);
	}
	//delete All Owners
	@DeleteMapping("/owners")
	public void deleteAllOwners(){
		owners.deleteAll();
	}
	//update a owner
	@PutMapping("/owners/{ownerId}")
	public void updateOwners(@PathVariable("ownerId") int ownerId,
							 @RequestBody Owner owner){
	Owner owner1 = 	owners.findById(ownerId).orElse(null);
		assert owner1 != null;
		owner1.setFirstName(owner.getFirstName());
	    owner1.setLastName(owner.getLastName());
	    owner1.setAddress(owner.getAddress());
		owner1.setCity(owner.getCity());
	    owner1.setEmail(owner.getEmail());
		owner1.setTelephone(owner.getTelephone());
    owners.save(owner1);
	}



}
