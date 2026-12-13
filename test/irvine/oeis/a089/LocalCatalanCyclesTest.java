package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a108.A108971;
import irvine.oeis.a113.A113963;
import irvine.oeis.a179.A179979;
import irvine.oeis.a246.A246704;
import junit.framework.TestCase;

/**
 * Tests the local Catalan cycle count and permutation fixed points.
 * @author Gregory Morse
 */
public class LocalCatalanCyclesTest extends TestCase {

  public void testOrbits() {
    final Sequence permutation = new A089859();
    final Sequence square = new A089864();
    final Sequence orbits = new A089407();
    int start = 0;
    for (int n = 0; n <= 8; ++n) {
      final int size = Functions.CATALAN.i(n);
      final int[] p = new int[size];
      final boolean[] seen = new boolean[size];
      for (int j = 0; j < size; ++j) {
        p[j] = permutation.next().intValueExact() - start;
      }
      int cycles = 0;
      for (int j = 0; j < size; ++j) {
        assertEquals(Z.valueOf(start + p[p[j]]), square.next());
        if (!seen[j]) {
          ++cycles;
          int v = j;
          do {
            seen[v] = true;
            v = p[v];
          } while (v != j);
        }
      }
      assertEquals(Z.valueOf(cycles), orbits.next());
      start += size;
    }
  }

  private static void checkFixed(final Sequence permutation, final Sequence fixed) {
    Z expected = fixed.next();
    for (int n = 1; n <= 500; ++n) {
      final Z pos = Z.valueOf(n);
      if (pos.equals(permutation.next())) {
        assertEquals(pos, expected);
        expected = fixed.next();
      } else {
        assertTrue(expected.compareTo(pos) > 0);
      }
    }
  }

  public void testFixedPoints() {
    checkFixed(new A108971(), new A179979());
    checkFixed(new A113963(), new A246704());
  }
}
