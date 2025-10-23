package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.exception.InvalidVisitIdException;
import com.codegnan.model.Visit;
import com.codegnan.service.VisitService;

@RestController
@RequestMapping("/visits/")
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
		RequestMethod.DELETE })


public class VisitController {
	
		@Autowired
		private VisitService visitService;

		private static final Logger log = LoggerFactory.getLogger(VisitController.class);
		
		
		@GetMapping("")
		public ResponseEntity<List<Visit>> viewAllVisits(){
			
			log.info("vistors details Fethched Successfully");
			return ResponseEntity.ok(visitService.findAllVisits());
		}
		
		@GetMapping("/{id}")
		public ResponseEntity<Visit> getVisitById(@PathVariable Integer id)throws InvalidVisitIdException{
			
			log.info("Visit details fetched successfully : Id {}",id);
			return ResponseEntity.ok(visitService.findVisitById(id));	
		}
		
		
		
		@PostMapping("")
		public ResponseEntity<Visit> saveVisit(@RequestBody Visit visit){
			Visit savedVisit = visitService.SaveVisit(visit);
			log.info("visit saved successfully ! with id {} ",savedVisit.getId());
			return ResponseEntity.ok(savedVisit);
		}
		
		
		@PutMapping("/{id}")
		public ResponseEntity<Visit> updateVisit(@PathVariable int id, @RequestBody Visit visit) throws InvalidVisitIdException{  // FIXED: Method name
			log.info("Updating Visit with id {}", id);
			
			// FIXED: Removed ID validation check - not needed as we're using path variable
			Visit updatedVisit = visitService.updateVisit(id, visit);
			
			log.info("Visit updated successfully with id {}", updatedVisit.getId());
			return ResponseEntity.ok(updatedVisit);
		}
		
		@DeleteMapping("/{id}")
		public ResponseEntity<Void> deleteVisit(@PathVariable int id) throws InvalidVisitIdException{
			visitService.deleteVisitById(id);
			return ResponseEntity.noContent().build();
		}
							

}
