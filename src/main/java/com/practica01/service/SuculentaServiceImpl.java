
package com.practica01.service;
import com.practica01.dao.SuculentaDao;
import com.practica01.domain.Suculenta;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class SuculentaServiceImpl implements SuculentaService {
    @Autowired private SuculentaDao suculentaDao;
    @Override @Transactional(readOnly = true)
    public List<Suculenta> getSuculentas() { return suculentaDao.findAll(); }
    @Override @Transactional(readOnly = true)
    public Suculenta getSuculenta(Suculenta suculenta) { return suculentaDao.findById(suculenta.getIdSuculenta()).orElse(null); }
    @Override @Transactional
    public void save(Suculenta suculenta) { suculentaDao.save(suculenta); }
    @Override @Transactional
    public void delete(Suculenta suculenta) { suculentaDao.delete(suculenta); }
}
