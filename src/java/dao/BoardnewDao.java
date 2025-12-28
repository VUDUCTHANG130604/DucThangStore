package dao;

import java.util.List;

import model.Boardnew;

public interface BoardnewDao {
	void insert(Boardnew boardnew);

	void edit(Boardnew boardnew);

	void delete(int id);

	Boardnew get(int id);
	
	Boardnew get(String name);

	List<Boardnew> getAll();
        
        int getTotalBoardnew();
        
        List<Boardnew> pagingBoardnew(int index);
        // Interface
        List<Boardnew> searchBoardnew(String keyword, int index);
        int countSearch(String keyword);


}
