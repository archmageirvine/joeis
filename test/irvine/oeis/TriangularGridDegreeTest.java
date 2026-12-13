package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.TriangularGridDegree.Symmetry;
import junit.framework.TestCase;

/**
 * Exhaustive small grids for the induced degree count.
 * @author Gregory Morse
 */
public class TriangularGridDegreeTest extends TestCase {

  private void check(final int degree, final Symmetry symmetry) {
    final Sequence seq = new TriangularGridDegree(degree, symmetry);
    for (int n = 0; n <= 5; ++n) {
      final int size = n * (n + 1) / 2;
      final int[] x = new int[size];
      final int[] y = new int[size];
      final int[] z = new int[size];
      int pos = 0;
      for (int a = 0; a < n; ++a) {
        for (int b = 0; a + b < n; ++b) {
          x[pos] = a;
          y[pos] = b;
          z[pos++] = n - 1 - a - b;
        }
      }
      final int[] rotation = new int[size];
      final int[] mirror = new int[size];
      final int[] adjacency = new int[size];
      for (int i = 0; i < size; ++i) {
        for (int j = 0; j < size; ++j) {
          if (x[i] == y[j] && y[i] == z[j] && z[i] == x[j]) {
            rotation[i] = j;
          }
          if (x[i] == y[j] && y[i] == x[j]) {
            mirror[i] = j;
          }
          if (Math.abs(x[i] - x[j]) + Math.abs(y[i] - y[j]) + Math.abs(z[i] - z[j]) == 2) {
            adjacency[i] |= 1 << j;
          }
        }
      }
      int count = 0;
      for (int bits = 0; bits < 1 << size; ++bits) {
        boolean valid = true;
        for (int i = 0; i < size && valid; ++i) {
          final int bit = (bits >>> i) & 1;
          valid = (bit == 0 || Integer.bitCount(bits & adjacency[i]) == degree)
            && (symmetry == Symmetry.NONE || symmetry == Symmetry.MIRROR || bit == ((bits >>> rotation[i]) & 1))
            && (symmetry == Symmetry.NONE || symmetry == Symmetry.ROTATION || bit == ((bits >>> mirror[i]) & 1));
        }
        if (valid) {
          ++count;
        }
      }
      assertEquals("n=" + n + ", " + symmetry, Z.valueOf(count), seq.next());
    }
  }

  public void testPairs() {
    for (final Symmetry symmetry : Symmetry.values()) {
      check(1, symmetry);
    }
  }

  public void testCycles() {
    for (final Symmetry symmetry : Symmetry.values()) {
      check(2, symmetry);
    }
  }
}
