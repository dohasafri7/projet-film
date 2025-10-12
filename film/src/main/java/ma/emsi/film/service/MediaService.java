package ma.emsi.film.service;

import ma.emsi.film.domain.entity.Media;
import java.util.List;

public interface MediaService {

        Media createMedia(Media media);
        Media getMediaById(Long id);
        List<Media> getAllMedia();
        List<Media> getMediaByGenre(String genre);
        List<Media> getMediaByType(String type);
        Media updateMedia(Media media);
        void deleteMedia(Long id);
    }
