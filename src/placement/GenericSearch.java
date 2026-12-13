
package placement;

import java.util.ArrayList;

public class GenericSearch<T> {

    public int search(ArrayList<T> list, T value) {

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).equals(value)) {
                return i;
            }
        }

        return -1;
    }
}
