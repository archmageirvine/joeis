package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a009.A009571;
import irvine.oeis.a046.A046858;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check the formerly unimplemented generators by finite exhaustive searches.
 * @author Gregory Morse
 */
public class UnimplementedRecoveryTest extends TestCase {

  private boolean hits(final int m, final List<Q> fractions) {
    final TreeSet<Q> grid = new TreeSet<>();
    for (int k = 1; k < m; ++k) {
      if (Functions.GCD.i(k, m) == 1) {
        grid.add(new Q(k, m));
      }
    }
    for (int j = 1; j < fractions.size(); ++j) {
      final Q x = grid.higher(fractions.get(j - 1));
      if (x == null || x.compareTo(fractions.get(j)) >= 0) {
        return false;
      }
    }
    return true;
  }

  public void testFareyDenominators() {
    final A009571 seq = new A009571();
    final TreeSet<Q> fractions = new TreeSet<>();
    for (int n = 1; n <= 8; ++n) {
      for (int a = 0; a <= n; ++a) {
        fractions.add(new Q(a, n));
      }
      final List<Q> sorted = new ArrayList<>(fractions);
      int m = 2;
      while (!hits(m, sorted)) {
        ++m;
      }
      assertEquals(Z.valueOf(m), seq.next());
    }
  }

  public void testDirectedGraphsWithLoops() {
    final A046858 seq = new A046858();
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 3; ++n) {
      final Set<Integer> classes = new HashSet<>();
      for (int mask = 0; mask < 1 << (n * n); ++mask) {
        int canon = mask;
        final Permutation perm = new Permutation(n);
        int[] p;
        while ((p = perm.next()) != null) {
          int image = 0;
          for (int x = 0; x < n; ++x) {
            for (int y = 0; y < n; ++y) {
              if ((mask & (1 << (x * n + y))) != 0) {
                image |= 1 << (p[x] * n + p[y]);
              }
            }
          }
          canon = Math.min(canon, image);
        }
        classes.add(canon);
      }
      final int[] histogram = new int[n * n + 1];
      for (final int graph : classes) {
        ++histogram[Integer.bitCount(graph)];
      }
      for (final int count : histogram) {
        assertEquals(Z.valueOf(count), seq.next());
      }
    }
  }
}
