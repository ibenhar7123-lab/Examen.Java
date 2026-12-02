package ma.project.service;

import ma.project.dao.GenericDao;
import ma.project.dao.IDao;
import ma.project.entities.Client;
import ma.project.entities.Location;
import ma.project.entities.Vehicule;

public interface IService {
IDao<Vehicule> vehiculeDao = new GenericDao<>();
IDao<Client> clientDao = new GenericDao<>();
IDao<Location> locationDao = new GenericDao<>();


}
