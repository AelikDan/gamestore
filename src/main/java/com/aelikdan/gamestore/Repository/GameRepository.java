package com.aelikdan.gamestore.Repository;

import org.springframework.data.repository.CrudRepository;

import com.aelikdan.gamestore.model.Game;

public interface GameRepository extends CrudRepository<Game,Integer> {

    
    
}
