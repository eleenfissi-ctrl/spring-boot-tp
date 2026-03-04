package com.alaa.parfum.service;

import java.util.List;
import com.alaa.repos.ParfumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
@Service
public class ParfumServiceelmpl implements ParfumService {
    @Autowired
	ParfumRepository ParfumRepository;
	
	@Override
	public Parfum saveParfum(Parfum p) {
		return ParfumRepository.save(p);
	}

	@Override
	public Parfum updateParfum(Parfum p) {
		return ParfumRepository.save(p);
	}

	@Override
	public void deleteParfum(Parfum p) {
		ParfumRepository.delete(p);
		
	}
    @Override
	public void deleteParfumById(Long id) {
		ParfumRepository.deleteById(id);
		
	}

	@Override
	public Parfum getParfum(Long id) {
		return ParfumRepository.findById(id).get();
	}

	@Override
	public List<Parfum> getAllParfums() {
		
		return ParfumRepository.findAll();
	}
    @Override
    public Page<Parfum> getAllParfumsParPage(int page, int size) {
   return ParfumRepository.findAll(PageRequest.of(page, size));
    }

	@Override
	public List<Parfum> findByGenre(Genre genre) {
		return ParfumRepository.findByGenre(genre);
	}

	@Override
	public List<Parfum> findByGenreIdGenre(Long id) {
		return ParfumRepository.findByGenreIdGenre(id);
	}
	

	@Override
	public List<Parfum> findByNomParfum(String nom) {
		return ParfumRepository.findByNomParfum(nom);
	}

	@Override
	public List<Parfum> findByNomParfumContains(String nom) {
		return ParfumRepository.findByNomParfumContains(nom);
	}

	@Override
	public List<Parfum> findByNomPrix(String nom, Double prix) {
		return ParfumRepository.findByNomPrix(nom, prix);
	}

	@Override
	public List<Parfum> findByOrderByNomParfumAsc() {
		return ParfumRepository.findByOrderByNomParfumAsc();
	}

	@Override
	public List<Parfum> trierParfumsNomsPrix() {
		return ParfumRepository.trierParfumsNomsPrix();
	}
    
	
}
