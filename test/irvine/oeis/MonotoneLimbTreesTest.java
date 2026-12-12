package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compares the cycle-index series to explicit sets and multisets of children.
 * @author Gregory Morse
 */
public class MonotoneLimbTreesTest extends TestCase {

  private static long forests(final List<int[]> choices, final int first, final int size, final int children, final int degree,
                              final boolean identity) {
    if (children == 0) {
      return size == 0 ? 1 : 0;
    }
    long count = 0;
    for (int j = first; j < choices.size(); ++j) {
      final int[] tree = choices.get(j);
      if (tree[0] <= size && tree[1] <= degree) {
        count += forests(choices, identity ? j + 1 : j, size - tree[0], children - 1, degree, identity);
      }
    }
    return count;
  }

  private static void compare(final int cap, final boolean identity) {
    final MonotoneLimbTrees grow = new MonotoneLimbTrees(false, identity, cap);
    final MonotoneLimbTrees batch = new MonotoneLimbTrees(false, identity, cap);
    batch.total(17);
    final List<int[]> choices = new ArrayList<>();
    choices.add(new int[] {1, 0});
    assertEquals(Z.ZERO, grow.total(0));
    assertEquals(Z.ONE, grow.count(1, 0));
    for (int n = 2; n <= 10; ++n) {
      final List<int[]> found = new ArrayList<>();
      int max = 0;
      for (int k = 1; k < n; ++k) {
        final long exact = k <= cap ? forests(choices, 0, n - 1, k, k, identity) : 0;
        if (exact != 0) {
          max = k;
        }
        assertEquals(Z.valueOf(exact), grow.count(n, k));
        assertEquals(Z.valueOf(exact), batch.count(n, k));
        for (long j = 0; j < exact; ++j) {
          found.add(new int[] {n, k});
        }
      }
      assertEquals(Z.valueOf(found.size()), grow.total(n));
      assertEquals(max, batch.lastDegree(n));
      choices.addAll(found);
    }
  }

  public void testMultisetsAndSets() {
    for (final boolean identity : new boolean[] {false, true}) {
      compare(3, identity);
      compare(10, identity);
    }
  }
}
