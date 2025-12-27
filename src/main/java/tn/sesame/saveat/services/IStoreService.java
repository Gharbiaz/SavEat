package tn.sesame.saveat.services;

import tn.sesame.saveat.DTO.StoreDTOs;
import java.util.List;

public interface IStoreService {
    StoreDTOs createStore(StoreDTOs dto);
    StoreDTOs getStoreById(Long id);
    List<StoreDTOs> getAllStores();
    StoreDTOs updateStore(Long id, StoreDTOs dto);
    void deleteStore(Long id);
}
