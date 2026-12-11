package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the forest recurrence against explicit multisets of smaller trees.
 * @author Gregory Morse
 */
public class ThickeningLimbTreesTest extends TestCase {

  private static long forests(final List<int[]> choices, final int first, final int size, final int remaining, final int degree) {
    if (remaining == 0) {
      return size == 0 ? 1 : 0;
    }
    long count = 0;
    for (int j = first; j < choices.size(); ++j) {
      final int[] tree = choices.get(j);
      if (tree[0] <= size && (tree[1] == 0 || tree[1] >= degree)) {
        count += forests(choices, j, size - tree[0], remaining - 1, degree);
      }
    }
    return count;
  }

  public void testExplicitMultisetsAndGrowth() {
    final ThickeningLimbTrees gradual = new ThickeningLimbTrees();
    final ThickeningLimbTrees batch = new ThickeningLimbTrees();
    batch.total(31);
    final List<int[]> choices = new ArrayList<>();
    choices.add(new int[] {1, 0});
    assertEquals(Z.ONE, gradual.count(1, 0));
    for (int n = 2; n <= 11; ++n) {
      final List<int[]> row = new ArrayList<>();
      for (int k = 1; k < n; ++k) {
        final long exact = forests(choices, 0, n - 1, k, k);
        assertEquals(Z.valueOf(exact), gradual.count(n, k));
        assertEquals(Z.valueOf(exact), batch.count(n, k));
        for (long j = 0; j < exact; ++j) {
          row.add(new int[] {n, k});
        }
      }
      assertEquals(Z.valueOf(row.size()), gradual.total(n));
      choices.addAll(row);
    }
  }
}
