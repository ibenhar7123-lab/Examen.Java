package ma.project.dao;

import java.util.ArrayList;
import java.util.List;

import ma.project.entities.Identifiable;


public class GenericDao<T extends Identifiable>implements IDao<T> {

	private List<T> elements = new ArrayList<>();

	@Override
	public boolean create(T objet) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public T findById(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<T> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean update(T objet) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean delete(int id) {
		// TODO Auto-generated method stub
		return false;
	}
	

}
