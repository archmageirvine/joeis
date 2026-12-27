package irvine.math.graph;

import irvine.math.z.Z;

/**
 * Count maximal cliques without retaining the cliques themselves.
 * @author Gregory Morse
 */
public final class CountMaximalCliques {

  private final int mWords;
  private final long[][] mNeighbors;
  private final long[][] mCandidates;
  private final long[][] mExcluded;
  private long mCount;
  private Z mTotal = Z.ZERO;

  private CountMaximalCliques(final Graph graph) {
    final int n = graph.order();
    mWords = (n + 63) >>> 6;
    mNeighbors = new long[n][mWords];
    mCandidates = new long[n + 1][mWords];
    mExcluded = new long[n + 1][mWords];
    for (int v = 0; v < n; ++v) {
      mCandidates[0][v >>> 6] |= 1L << v;
      int u = -1;
      while ((u = graph.nextVertex(v, u)) != -1) {
        if (v != u) {
          mNeighbors[v][u >>> 6] |= 1L << u;
        }
      }
    }
  }

  // Bron-Kerbosch pivot minimizing the number of branches.
  private int pivot(final long[] p, final long[] x) {
    int best = Integer.MAX_VALUE;
    int pivot = -1;
    for (int i = 0; i < mWords; ++i) {
      for (long u = p[i] | x[i]; u != 0; u &= u - 1) {
        final int v = 64 * i + Long.numberOfTrailingZeros(u);
        int score = 0;
        for (int j = 0; j < mWords; ++j) {
          score += Long.bitCount(p[j] & ~mNeighbors[v][j]);
        }
        if (score < best) {
          if (score == 0) {
            return v;
          }
          best = score;
          pivot = v;
        }
      }
    }
    return pivot;
  }

  private void search(final int depth) {
    final long[] p = mCandidates[depth];
    final long[] x = mExcluded[depth];
    final int u = pivot(p, x);
    if (u == -1) {
      if (++mCount == Long.MAX_VALUE) {
        mTotal = mTotal.add(mCount);
        mCount = 0;
      }
      return;
    }
    for (int i = 0; i < mWords; ++i) {
      for (long choices = p[i] & ~mNeighbors[u][i]; choices != 0; choices &= choices - 1) {
        final int v = 64 * i + Long.numberOfTrailingZeros(choices);
        for (int j = 0; j < mWords; ++j) {
          mCandidates[depth + 1][j] = p[j] & mNeighbors[v][j];
          mExcluded[depth + 1][j] = x[j] & mNeighbors[v][j];
        }
        search(depth + 1);
        p[i] &= ~(1L << v);
        x[i] |= 1L << v;
      }
    }
  }

  /**
   * Count maximal cliques of a simple graph.
   * @param graph the graph
   * @return the number of maximal cliques
   */
  public static Z count(final Graph graph) {
    final CountMaximalCliques counter = new CountMaximalCliques(graph);
    counter.search(0);
    return counter.mTotal.add(counter.mCount);
  }
}
