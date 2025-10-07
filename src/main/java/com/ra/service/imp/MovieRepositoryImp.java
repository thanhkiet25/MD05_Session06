package com.ra.service.imp;
import com.ra.model.dto.MovieDTO;
import com.ra.model.entity.Movie;
import com.ra.repository.MovieRepository;
import com.ra.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieRepositoryImp  implements MovieService {
    @Autowired
    private MovieRepository movieRepository;
    @Override
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public Movie addMovie(MovieDTO movieDTO) {
       try{
           return movieRepository.save(ConvertMovieDTOtoMovie(movieDTO));
       }catch(Exception e){
           e.printStackTrace();
           return null;
       }
    }

    @Override
    public Movie findById(Long id) {
        return movieRepository.findById(id).orElseThrow(()->new RuntimeException("Movie not found"));
    }

    @Override
    public Movie updateMovie(Long id, MovieDTO movieDTO) {
        Movie movie = findById(id);
        if(movie != null){
            Movie newMovie = ConvertMovieDTOtoMovie(movieDTO);
          newMovie.setId(id);
          try{
              return movieRepository.save(newMovie);
          }catch(Exception e){
              e.printStackTrace();
              return null;
          }
        }else {
            return null;
        }
    }

    @Override
    public boolean deleteMovie(Long id) {
        Movie movie = findById(id);
        if(movie != null){
           try{
               movieRepository.delete(movie);
               return true;
           }catch(Exception e){
               e.printStackTrace();
               return false;
           }
        }else{
            return false;
        }
    }
    public Movie ConvertMovieDTOtoMovie(MovieDTO movieDTO){
        return Movie
                .builder()
                .title(movieDTO.getTitle())
                .description(movieDTO.getDescription())
                .duration(movieDTO.getDuration())
                .build();
    }
}
