package irvine.oeis.a081;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CatalanFixedCycles;
import irvine.oeis.a057.A057163;
import irvine.oeis.a057.A057164;
import junit.framework.TestCase;

/**
 * Compare fixed-end counting against whole cycles of the existing permutations.
 * @author Gregory Morse
 */
public class CatalanFixedCyclesTest extends TestCase {

  public void testCategoriesByWholeCycles() {
    final A057163 i = new A057163();
    final A057164 j = new A057164();
    int offset = 0;
    for (int n = 0; n <= 7; ++n) {
      final int size = Functions.CATALAN.i(n);
      final int[] mirror = new int[size];
      final int[] plane = new int[size];
      final boolean[] seen = new boolean[size];
      for (int k = 0; k < size; ++k) {
        mirror[k] = i.next().intValueExact() - offset;
        plane[k] = j.next().intValueExact() - offset;
      }
      int mixed = 0;
      int binaryPair = 0;
      int planePair = 0;
      for (int k = 0; k < size; ++k) {
        if (!seen[k]) {
          int binary = 0;
          int general = 0;
          int t = k;
          do {
            seen[t] = true;
            if (mirror[t] == t) {
              ++binary;
            }
            if (plane[t] == t) {
              ++general;
            }
            t = plane[mirror[t]];
          } while (t != k);
          if (binary == 1 && general == 1) {
            ++mixed;
          } else if (binary == 2) {
            ++binaryPair;
          } else if (general == 2) {
            ++planePair;
          }
        }
      }
      assertEquals("mixed n=" + n, Z.valueOf(mixed), CatalanFixedCycles.mixed(n));
      assertEquals("binary n=" + n, Z.valueOf(binaryPair), CatalanFixedCycles.binaryPair(n));
      assertEquals("plane n=" + n, Z.valueOf(planePair), CatalanFixedCycles.planePair(n));
      offset += size;
    }
  }
}
