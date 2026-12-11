package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a004.A004111;
import junit.framework.TestCase;

/**
 * Verifies the degree counts by selecting explicit sets of child types by size.
 * @author Gregory Morse
 */
public class IdentityTreeRootDegreesTest extends TestCase {

  public void testChildSets() {
    final int last = 28;
    final A004111 population = new A004111();
    final Z[][] sets = new Z[last][last];
    for (final Z[] row : sets) {
      Arrays.fill(row, Z.ZERO);
    }
    sets[0][0] = Z.ONE;
    for (int size = 1; size < last; ++size) {
      // Select j out of the known population of size size. Descend in
      // total size to keep choices in this group from being reused.
      final Z options = population.a(size);
      for (int m = last - 1 - size; m >= 0; --m) {
        for (int k = 0; k <= m; ++k) {
          if (!sets[m][k].isZero()) {
            for (int j = 1; m + size * j < last; ++j) {
              sets[m + size * j][k + j] = sets[m + size * j][k + j].add(sets[m][k].multiply(Binomial.binomial(options, j)));
            }
          }
        }
      }
    }
    final IdentityTreeRootDegrees full = new IdentityTreeRootDegrees();
    final IdentityTreeRootDegrees partial = new IdentityTreeRootDegrees(4);
    full.lastDegree(last);
    for (int n = 1; n <= last; ++n) {
      Z total = Z.ZERO;
      Z weighted = Z.ZERO;
      int max = 0;
      for (int k = 0; k < n; ++k) {
        final Z expected = sets[n - 1][k];
        if (expected.signum() != 0) {
          max = k;
        }
        total = total.add(expected);
        weighted = weighted.add(expected.multiply(k));
        assertEquals(expected, full.count(n, k));
        assertEquals(k <= 4 ? expected : Z.ZERO, partial.count(n, k));
      }
      assertEquals(total, population.a(n));
      assertEquals(max, full.lastDegree(n));
      assertEquals(weighted, full.forestSizeSum(n - 1));
    }
  }
}
