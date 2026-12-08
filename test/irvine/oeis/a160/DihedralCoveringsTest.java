package irvine.oeis.a160;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent enumeration of small dihedral voltage coverings.
 * @author Gregory Morse
 */
public class DihedralCoveringsTest extends TestCase {

  private static int multiply(final int m, final int x, final int y) {
    final int rotation = Math.floorMod(x % m + (x < m ? y % m : -(y % m)), m);
    return rotation + ((x < m) == (y < m) ? 0 : m);
  }

  private static void check(final int m, final int n) {
    final int order = 2 * m;
    final int[] voltage = new int[n];
    final int[] index = new int[order];
    final int[] queue = new int[order];
    final int[] edges = new int[order * n];
    final Set<String> all = new HashSet<>();
    final Set<String> connected = new HashSet<>();
    int k;
    do {
      Arrays.fill(index, -1);
      index[0] = 0;
      int size = 1;
      // Canonical labeled transitions from the identity. All components
      // of a voltage covering are isomorphic copies of this component.
      for (int i = 0; i < size; ++i) {
        for (int j = 0; j < n; ++j) {
          final int target = multiply(m, queue[i], voltage[j]);
          if (index[target] < 0) {
            index[target] = size;
            queue[size++] = target;
          }
          edges[n * i + j] = index[target];
        }
      }
      final String code = Arrays.toString(Arrays.copyOf(edges, size * n));
      all.add(code);
      if (size == order) {
        connected.add(code);
      }
      k = 0;
      while (k < n && ++voltage[k] == order) {
        voltage[k++] = 0;
      }
    } while (k < n);
    assertEquals(Z.valueOf(connected.size()), DihedralCoverings.connected(m, n));
    assertEquals(Z.valueOf(all.size()), DihedralCoverings.all(m, n));
  }

  public void testOddAndEven() {
    for (int m = 3; m <= 8; ++m) {
      for (int n = 1; n <= 3; ++n) {
        check(m, n);
      }
    }
  }

  public void testD9() {
    check(9, 4);
    assertEquals(Z.valueOf(1755), DihedralCoverings.connected(9, 4));
  }
}
