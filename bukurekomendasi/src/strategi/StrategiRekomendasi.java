
package strategi;

import buku.Buku;
import user.User;
import java.util.List;

public interface StrategiRekomendasi {
    List<Buku> rekomendasikanBuku(User user);
}