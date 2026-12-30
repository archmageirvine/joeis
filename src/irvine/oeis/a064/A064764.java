package irvine.oeis.a064;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A064764 Largest integer m such that every permutation (p_1, ..., p_n) of (1, ..., n) satisfies lcm(p_i, p_{i+1}) &gt;= m for some i, 1 &lt;= i &lt;= n-1.
 * @author Gregory Morse
 */
public class A064764 extends Sequence1 {

  private final int mFirst;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param cyclic require the last and first entries to be adjacent
   */
  protected A064764(final boolean cyclic) {
    // An extra vertex 0, adjacent to everything, converts paths to cycles.
    mFirst = cyclic ? 1 : 0;
  }

  /** Construct the sequence. */
  public A064764() {
    this(false);
  }

  private int find(final int[] parent, final int i) {
    if (parent[i] != i) {
      parent[i] = find(parent, parent[i]);
    }
    return parent[i];
  }

  // Removing s vertices from a cycle leaves at most s components (s > 0).
  // At equality no edge within the removed set can be used.
  private int cut(final long[][] cost, final long limit) {
    final int[] parent = new int[mN + 1];
    int components = 0;
    int tight = 0;
    for (int i = mN; i >= 1; --i) {
      parent[i] = i;
      ++components;
      for (int j = i + 1; j <= mN; ++j) {
        if (cost[i][j] <= limit) {
          final int root = find(parent, j);
          if (root != i) {
            parent[root] = i;
            --components;
          }
        }
      }
      final int removed = i - mFirst;
      if (components > Math.max(1, removed)) {
        return -1;
      }
      if (components == removed) {
        tight = Math.max(tight, i - 1);
      }
    }
    return tight;
  }

  // mate[v] is the other end of the current path, v for a singleton,
  // or -1 for an interior vertex. Only the last edge may close a cycle.
  private boolean join(final boolean[][] adj, final int[] mate, final int paths) {
    final int[] slack = new int[mN + 1];
    int a = -1;
    for (int i = mN; i >= mFirst; --i) {
      if (mate[i] >= 0) {
        if (paths == 1) {
          return adj[i][mate[i]];
        }
        slack[i] = mate[i] == i ? -2 : -1;
        for (int j = mFirst; j <= mN; ++j) {
          if (adj[i][j] && mate[j] >= 0 && mate[i] != j) {
            ++slack[i];
          }
        }
        if (slack[i] < 0) {
          return false;
        }
        if (a < 0 || slack[i] < slack[a]) {
          a = i;
        }
      }
    }
    final Integer[] choices = new Integer[mN];
    int count = 0;
    for (int b = mN; b >= mFirst; --b) {
      if (adj[a][b] && mate[b] >= 0 && mate[a] != b) {
        choices[count++] = b;
      }
    }
    Arrays.sort(choices, 0, count, (u, v) -> Integer.compare(slack[u], slack[v]));
    for (int k = 0; k < count; ++k) {
      final int b = choices[k];
      final int[] next = mate.clone();
      next[a] = -1;
      next[b] = -1;
      next[mate[a]] = mate[b];
      next[mate[b]] = mate[a];
      if (join(adj, next, paths - 1)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (++mN <= 2) {
      return Z.valueOf(mN);
    }
    final long[][] cost = new long[mN + 1][mN + 1];
    for (int i = 1; i < mN; ++i) {
      for (int j = i + 1; j <= mN; ++j) {
        cost[i][j] = Functions.LCM.l(i, j);
      }
    }
    for (long limit = mN; ; ++limit) {
      final int tight = cut(cost, limit);
      if (tight >= 0) {
        final boolean[][] adj = new boolean[mN + 1][mN + 1];
        final int[] mate = new int[mN + 1];
        for (int j = mFirst; j <= mN; ++j) {
          mate[j] = j;
          for (int i = mFirst; i < j; ++i) {
            adj[i][j] = j > tight && cost[i][j] <= limit;
            adj[j][i] = adj[i][j];
          }
        }
        if (join(adj, mate, mN + 1 - mFirst)) {
          return Z.valueOf(limit);
        }
      }
    }
  }
}
