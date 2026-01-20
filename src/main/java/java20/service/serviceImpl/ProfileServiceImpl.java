package java20.service.serviceImpl;

import java20.dao.PostDao;
import java20.dao.ProfileDao;
import java20.dao.daoImpl.PostDaoImpl;
import java20.dao.daoImpl.ProfileDaoImpl;
import java20.entity.Post;
import java20.entity.Profile;
import java20.service.PostService;
import java20.service.ProfileService;

public class ProfileServiceImpl implements ProfileService {
   ProfileDao profileDao=new ProfileDaoImpl();

    @Override
    public void saveProfile(Profile profile) {
        profileDao.saveProfile(profile);
    }

    @Override
    public Profile findProfileByUserId(Long id) {
        return profileDao.findProfileByUserId(id);
    }

    @Override
    public void deleteUProfileByUserId(Long id) {
        profileDao.deleteUProfileByUserId(id);
    }
}
