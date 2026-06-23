
package com.practica01.service;
import com.practica01.domain.Suculenta;
import java.util.List;
public interface SuculentaService {
    public List<Suculenta> getSuculentas();
    public Suculenta getSuculenta(Suculenta suculenta);
    public void save(Suculenta suculenta);
    public void delete(Suculenta suculenta);
}
