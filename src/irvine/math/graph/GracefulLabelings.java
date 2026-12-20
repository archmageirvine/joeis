package irvine.math.graph;

import java.util.Arrays;
import java.util.HashMap;

import irvine.math.z.Z;

/**
 * Count graceful labelings of connected simple graphs.
 * @author Gregory Morse
 */
public final class GracefulLabelings {

  private final int[] mAdj;
  private final int[] mVertex;
  private final int[] mLabel;
  private final int mSize;

  private GracefulLabelings(final Graph graph) {
    mSize = graph.size();
    if (mSize >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException();
    }
    mAdj = new int[graph.order()];
    for (int i = 0; i < mAdj.length; ++i) {
      int v = -1;
      while ((v = graph.nextVertex(i, v)) >= 0) {
        mAdj[i] |= 1 << v;
      }
    }
    mVertex = new int[mSize + 1];
    Arrays.fill(mVertex, -1);
    mLabel = new int[mAdj.length];
  }

  private int use(final int v, final int label, final int free, int missing) {
    for (int t = mAdj[v] & ~free; t != 0; t &= t - 1) {
      final int bit = 1 << Math.abs(label - mLabel[Integer.numberOfTrailingZeros(t)]);
      if ((missing & bit) == 0) {
        return -1;
      }
      missing ^= bit;
    }
    return missing;
  }

  private long attach(final int from, final int label, final int free, final int missing, final int labels) {
    long sum = 0;
    for (int t = mAdj[from] & free; t != 0; t &= t - 1) {
      final int v = Integer.numberOfTrailingZeros(t);
      final int left = use(v, label, free, missing);
      if (left >= 0) {
        mLabel[v] = label;
        mVertex[label] = v;
        sum = Math.addExact(sum, search(free ^ (1 << v), left, labels ^ (1 << label)));
        mVertex[label] = -1;
      }
    }
    return sum;
  }

  private long search(final int free, final int missing, final int labels) {
    if (missing == 0) {
      return 1;
    }
    // Each unlabeled vertex must be able to realize every incident
    // edge to an already labeled neighbor with unused differences.
    final int reverse = Integer.reverse(missing);
    for (int t = free; t != 0; t &= t - 1) {
      final int u = Integer.numberOfTrailingZeros(t);
      int choices = labels;
      for (int j = mAdj[u] & ~free; j != 0; j &= j - 1) {
        final int x = mLabel[Integer.numberOfTrailingZeros(j)];
        choices &= (missing << x) | (reverse >>> (31 - x));
      }
      if (choices == 0) {
        return 0;
      }
      if ((choices & (choices - 1)) == 0) {
        final int x = Integer.numberOfTrailingZeros(choices);
        final int left = use(u, x, free, missing);
        if (left < 0) {
          return 0;
        }
        mLabel[u] = x;
        mVertex[x] = u;
        final long count = search(free ^ (1 << u), left, labels ^ choices);
        mVertex[x] = -1;
        return count;
      }
    }
    // Realize the largest missing difference. Every edge between
    // previously assigned vertices has already used its difference.
    final int d = Integer.SIZE - 1 - Integer.numberOfLeadingZeros(missing);
    long sum = 0;
    for (int a = 0, b = d; b <= mSize; ++a, ++b) {
      if (mVertex[a] >= 0) {
        if (mVertex[b] < 0) {
          sum = Math.addExact(sum, attach(mVertex[a], b, free, missing, labels));
        }
      } else if (mVertex[b] >= 0) {
        sum = Math.addExact(sum, attach(mVertex[b], a, free, missing, labels));
      } else {
        for (int t = free; t != 0; t &= t - 1) {
          final int u = Integer.numberOfTrailingZeros(t);
          final int left = use(u, a, free, missing);
          if (left >= 0 && (left & (1 << d)) != 0) {
            mLabel[u] = a;
            mVertex[a] = u;
            sum = Math.addExact(sum, attach(u, b, free ^ (1 << u), left, labels ^ (1 << a)));
            mVertex[a] = -1;
          }
        }
      }
    }
    return sum;
  }

  // Mark the edge by attaching a unique maximum-degree vertex to both
  // endpoints and enough leaves. Its non-leaf neighbors recover the edge.
  private String key(final int u, final int v) {
    final int n = mAdj.length;
    int max = 0;
    for (final int a : mAdj) {
      max = Math.max(max, Integer.bitCount(a));
    }
    final Graph g = GraphFactory.create(n + 1 + max);
    for (int i = 0; i < n; ++i) {
      for (int t = mAdj[i] & ((1 << i) - 1); t != 0; t &= t - 1) {
        g.addEdge(i, Integer.numberOfTrailingZeros(t));
      }
    }
    g.addEdge(n, u);
    g.addEdge(n, v);
    for (int i = 1; i <= max; ++i) {
      g.addEdge(n, n + i);
    }
    return Graph6.toGraph6(GraphUtils.canon(g));
  }

  private long count() {
    // The edge of maximum difference has labels 0 and m. Fix its
    // orientation to account for complementation and cache edge orbits.
    final HashMap<String, Long> counts = new HashMap<>();
    long sum = 0;
    for (int u = 0; u < mAdj.length; ++u) {
      for (int t = mAdj[u] & ((1 << u) - 1); t != 0; t &= t - 1) {
        final int v = Integer.numberOfTrailingZeros(t);
        final String key = key(u, v);
        Long c = counts.get(key);
        if (c == null) {
          mVertex[0] = u;
          mVertex[mSize] = v;
          mLabel[u] = 0;
          mLabel[v] = mSize;
          c = search(((1 << mAdj.length) - 1) ^ (1 << u) ^ (1 << v), (1 << mSize) - 2, (1 << mSize) - 2);
          counts.put(key, c);
        }
        sum = Math.addExact(sum, c);
      }
    }
    return sum;
  }

  /**
   * Count all graceful labelings.
   * @param graph connected simple graph
   * @return number of labelings
   */
  public static Z total(final Graph graph) {
    return graph.order() == 1 ? Z.ONE : Z.valueOf(new GracefulLabelings(graph).count()).multiply2();
  }

  /**
   * Count labelings modulo graph symmetries and subtractive complementation.
   * @param graph connected simple graph
   * @return number of fundamentally different graceful labelings
   */
  public static Z fundamental(final Graph graph) {
    if (graph.order() <= 2) {
      return Z.ONE;
    }
    final GracefulLabelings counter = new GracefulLabelings(graph);
    return Z.valueOf(counter.count()).divide(GraphUtils.automorphismSize(graph));
  }
}
