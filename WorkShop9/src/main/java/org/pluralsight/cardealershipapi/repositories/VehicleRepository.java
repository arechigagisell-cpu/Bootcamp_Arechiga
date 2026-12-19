package org.pluralsight.cardealershipapi.repositories;

import org.pluralsight.cardealershipapi.models.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

}
