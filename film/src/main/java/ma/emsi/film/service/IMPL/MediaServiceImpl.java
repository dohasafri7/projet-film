package ma.emsi.film.service.IMPL;

import ma.emsi.film.domain.entity.Media;
import ma.emsi.film.repository.MediaRepository;
import ma.emsi.film.service.MediaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MediaServiceImpl implements MediaService {

    private final MediaRepository mediaRepository;

    @Autowired
    public MediaServiceImpl(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    @Override
    public Media createMedia(Media media) {
        return mediaRepository.save(media);
    }

    @Override
    @Transactional(readOnly = true)
    public Media getMediaById(Long id) {
        return mediaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Média non trouvé : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Media> getAllMedia() {
        return mediaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Media> getMediaByGenre(String genre) {
        return mediaRepository.findByGenreContainingIgnoreCase(genre);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Media> getMediaByType(String type) {
        return mediaRepository.findByType(type);
    }

    @Override
    public Media updateMedia(Media media) {
        Media existing = getMediaById(media.getId());
        existing.setTitle(media.getTitle());
        existing.setGenre(media.getGenre());
        existing.setType(media.getType());
        existing.setDescription(media.getDescription());
        return mediaRepository.save(existing);
    }

    @Override
    public void deleteMedia(Long id) {
        if (!mediaRepository.existsById(id)) {
            throw new EntityNotFoundException("Média non trouvé : " + id);
        }
        mediaRepository.deleteById(id);
    }
}