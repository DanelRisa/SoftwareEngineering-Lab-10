package lab10.lab10.repositories;

import lab10.lab10.models.Country;
import lab10.lab10.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByManufacturer(Country manufacturer);
}