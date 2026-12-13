package irvine.oeis.a088;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayList;
import java.util.List;

/**
 * A088443 A linear version of the Josephus problem: a(n) = the function w_3(n).
 * @author Gregory Morse
 */
public class A088443 extends Sequence1 {

  private int mN = 0;

  /**
   * Successive removals on a line, reversing at each endpoint without counting it twice.
   * @param n number of people
   * @param step count per removal
   * @return the removal order, with the survivor last
   */
  public static int[] eliminationOrder(final int n, final int step) {
    final List<Integer> line = new ArrayList<>();
    for (int j = 1; j <= n; ++j) {
      line.add(j);
    }
    final int[] order = new int[n];
    int i = 0;
    int direction = 1;
    int count = 0;
    int removed = 0;
    while (line.size() > 1) {
      final boolean end = i + direction < 0 || i + direction >= line.size();
      if (++count == step) {
        order[removed++] = line.remove(i);
        count = 0;
        if (end) {
          direction = -direction;
        }
        if (direction < 0) {
          --i;
        }
      } else {
        if (end) {
          direction = -direction;
        }
        i += direction;
      }
    }
    order[removed] = line.get(0);
    return order;
  }

  @Override
  public Z next() {
    return Z.valueOf(eliminationOrder(++mN, 3)[mN - 1]);
  }
}
