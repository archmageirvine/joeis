package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.StructuredThinningTrees.Structure;
import junit.framework.TestCase;

/**
 * Direct labelled-tree and cyclic-child checks.
 * @author Gregory Morse
 */
public class StructuredThinningTreesTest extends TestCase {

  private static boolean admissible(final boolean[][] graph, final int[] deg, final int last, final int u,
                                    final int limit, final boolean increasing) {
    final int degree = deg[u] - (last >= 0 ? 1 : 0);
    if (degree > limit || (increasing && last >= u)) {
      return false;
    }
    for (int v = 0; v < graph.length; ++v) {
      if (graph[u][v] && v != last && !admissible(graph, deg, u, v, degree, increasing)) {
        return false;
      }
    }
    return true;
  }

  private static void prufer(final int[] word, final int i, final int n, final long[] counts) {
    if (i < word.length) {
      for (int x = 0; x < n; ++x) {
        word[i] = x;
        prufer(word, i + 1, n, counts);
      }
      return;
    }
    final int[] degrees = new int[n];
    Arrays.fill(degrees, 1);
    for (final int value : word) {
      ++degrees[value];
    }
    final int[] remain = degrees.clone();
    final boolean[][] graph = new boolean[n][n];
    for (final int value : word) {
      int leaf = 0;
      while (remain[leaf] != 1) {
        ++leaf;
      }
      graph[leaf][value] = true;
      graph[value][leaf] = true;
      --remain[leaf];
      --remain[value];
    }
    int a = 0;
    while (remain[a] != 1) {
      ++a;
    }
    int b = a + 1;
    while (remain[b] != 1) {
      ++b;
    }
    graph[a][b] = true;
    graph[b][a] = true;
    for (int root = 0; root < n; ++root) {
      if (admissible(graph, degrees, -1, root, n, false)) {
        ++counts[0];
      }
    }
    if (admissible(graph, degrees, -1, 0, n, true)) {
      ++counts[1];
    }
  }

  private static void cyclicForests(final List<int[]> smaller, final int[] children, final int j,
                                    final int remaining, final Set<String> seen) {
    if (j == children.length) {
      if (remaining == 0) {
        String representative = null;
        final int[] copy = new int[children.length];
        for (int start = 0; start < children.length; ++start) {
          for (int i = 0; i < children.length; ++i) {
            copy[i] = children[(start + i) % children.length];
          }
          final String label = Arrays.toString(copy);
          if (representative == null || label.compareTo(representative) < 0) {
            representative = label;
          }
        }
        seen.add(representative);
      }
      return;
    }
    for (int i = 0; i < smaller.size(); ++i) {
      final int[] child = smaller.get(i);
      if (child[0] <= remaining && child[1] <= children.length) {
        children[j] = i;
        cyclicForests(smaller, children, j + 1, remaining - child[0], seen);
      }
    }
  }

  public void testLabelledTrees() {
    final StructuredThinningTrees labelled = new StructuredThinningTrees(Structure.LABELLED);
    final StructuredThinningTrees increasing = new StructuredThinningTrees(Structure.INCREASING);
    assertEquals(Z.ONE, labelled.count(1));
    assertEquals(Z.ONE, increasing.count(1));
    for (int n = 2; n <= 6; ++n) {
      final long[] exact = new long[2];
      prufer(new int[n - 2], 0, n, exact);
      assertEquals(Z.valueOf(exact[0]), labelled.count(n));
      assertEquals(Z.valueOf(exact[1]), increasing.count(n));
    }
  }

  public void testMobiles() {
    final StructuredThinningTrees mobiles = new StructuredThinningTrees(Structure.MOBILE);
    final List<int[]> smaller = new ArrayList<>();
    smaller.add(new int[] {1, 0});
    assertEquals(Z.ONE, mobiles.count(1));
    for (int n = 2; n <= 9; ++n) {
      final List<int[]> row = new ArrayList<>();
      for (int k = 1; k < n; ++k) {
        final Set<String> seen = new HashSet<>();
        cyclicForests(smaller, new int[k], 0, n - 1, seen);
        for (int j = 0; j < seen.size(); ++j) {
          row.add(new int[] {n, k});
        }
      }
      assertEquals(Z.valueOf(row.size()), mobiles.count(n));
      smaller.addAll(row);
    }
  }

  private static boolean isPrime(final int n) {
    for (int d = 2; d * d <= n; ++d) {
      if (n % d == 0) {
        return false;
      }
    }
    return n >= 2;
  }

  private static void testCodes(final boolean strict, final boolean identity) {
    final int max = 500;
    final int[] rank = new int[max + 1];
    int primes = 0;
    for (int i = 2; i <= max; ++i) {
      if (isPrime(i)) {
        rank[i] = ++primes;
      }
    }
    final int[] degree = new int[max + 1];
    final MatulaThinningSequence seq = new MatulaThinningSequence(strict, identity);
    assertEquals(Z.ONE, seq.next());
    for (int i = 2; i <= max; ++i) {
      int x = i;
      int d = 0;
      int large = -1;
      boolean valid = true;
      for (int p = 2; p <= x; ++p) {
        if (x % p == 0) {
          int expo = 0;
          while (x % p == 0) {
            x /= p;
            ++expo;
          }
          final int child = degree[rank[p]];
          valid &= child >= 0 && (!identity || expo == 1);
          large = Math.max(large, child);
          d += expo;
        }
      }
      degree[i] = valid && (strict ? large < d : large <= d) ? d : -1;
      if (degree[i] >= 0) {
        assertEquals(Z.valueOf(i), seq.next());
      }
    }
    assertTrue(seq.next().compareTo(Z.valueOf(max)) > 0);
  }

  public void testMatulaCodes() {
    testCodes(false, false);
    testCodes(true, false);
    testCodes(false, true);
  }
}
