package java20.dao;

import java20.entity.Profile;
import java20.entity.User;

public interface ProfileDao {
    void saveProfile( Profile profile);
    Profile findProfileByUserId(Long id);
    void deleteUProfileByUserId(Long id);
}
