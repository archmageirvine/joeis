package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the degree recurrences with explicit child multisets of small rooted trees.
 * @author Gregory Morse
 */
public class RootedTreeDegreeCountsTest extends TestCase {

  private static void append(final List<List<Integer>> children, final int size, final int start,
                             final int k, final List<Integer> degrees, final List<List<Integer>> out) {
    if (size == 0) {
      final List<Integer> tree = new ArrayList<>(degrees);
      if (k > 0) {
        tree.add(k);
      }
      out.add(tree);
      return;
    }
    for (int j = start; j < children.size(); ++j) {
      final List<Integer> child = children.get(j);
      int edges = 0;
      for (final int d : child) {
        edges += d;
      }
      if (edges + 1 <= size) {
        final List<Integer> next = new ArrayList<>(degrees);
        next.addAll(child);
        append(children, size - edges - 1, j, k + 1, next, out);
      }
    }
  }

  public void testChildMultisets() {
    final RootedTreeDegreeCounts.Odd odd = new RootedTreeDegreeCounts.Odd();
    final RootedTreeDegreeCounts.Uniform uniform = new RootedTreeDegreeCounts.Uniform();
    final RootedTreeDegreeCounts.Distinct distinct = new RootedTreeDegreeCounts.Distinct();
    final List<List<Integer>> pool = new ArrayList<>();
    for (int n = 1; n <= 9; ++n) {
      final List<List<Integer>> trees = new ArrayList<>();
      append(pool, n - 1, 0, 0, List.of(), trees);
      // Equal degree lists may correspond to different types; keep one
      // indexed entry per tree and never merge those equal lists.
      final long wantOdd = trees.stream().filter(t -> t.stream().allMatch(k -> (k & 1) == 1)).count();
      final long wantDistinct = trees.stream().filter(t -> t.stream().distinct().count() == t.size()).count();
      assertEquals(Z.valueOf(wantOdd), odd.next());
      assertEquals(Z.valueOf(wantDistinct), distinct.count(n));
      for (int k = 0; k < n; ++k) {
        final int arity = k;
        final long want = trees.stream().filter(t -> t.isEmpty() ? arity == 0 : t.stream().allMatch(d -> d == arity)).count();
        assertEquals(Z.valueOf(want), uniform.count(n, k));
      }
      pool.addAll(trees);
    }
  }
}
