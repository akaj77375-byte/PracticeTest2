package java20.service;

import java20.entity.Profile;

public interface ProfileService {
    void saveProfile( Profile profile);
    Profile findProfileByUserId(Long id);
    void deleteUProfileByUserId(Long id);
}
