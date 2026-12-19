package org.pluralsight.cardealershipapi.repositories;

import org.pluralsight.cardealershipapi.models.Dealership;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealershipRepository extends JpaRepository<Dealership, Integer> {

}
