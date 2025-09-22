package ttv.poltoraha.pivka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ttv.poltoraha.pivka.entity.Quote;

public interface QuoteRepository extends JpaRepository<Quote, Integer> {
}
