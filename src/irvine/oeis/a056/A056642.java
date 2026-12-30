package irvine.oeis.a056;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A056642 Number of linear spaces on n (labeled) points.
 * @author Gregory Morse
 */
public class A056642 extends Sequence1 {

  private final Map<long[], Z> mCache = new TreeMap<>(Arrays::compare);
  private int mN = 0;

  // Delete the last point. Its lines partition its remaining neighbours
  // into cliques; pairs within each clique can no longer be used.
  private Z partition(final long[] graph, final long remaining) {
    if (remaining == 0) {
      return count(graph);
    }
    final long bit = Long.lowestOneBit(remaining);
    return choose(graph, remaining, bit, remaining & graph[Long.numberOfTrailingZeros(bit)]);
  }

  private Z choose(final long[] graph, final long remaining, final long line, final long candidates) {
    if (candidates != 0) {
      final long bit = Long.lowestOneBit(candidates);
      return choose(graph, remaining, line, candidates ^ bit)
        .add(choose(graph, remaining, line | bit, candidates & graph[Long.numberOfTrailingZeros(bit)]));
    }
    final long[] next = graph.clone();
    for (long m = line; m != 0; m &= m - 1) {
      next[Long.numberOfTrailingZeros(m)] &= ~line;
    }
    return partition(next, remaining ^ line);
  }

  private Z count(final long[] graph) {
    final int n = graph.length;
    if (n < 3) {
      return Z.ONE;
    }
    // Sort by decreasing degree to improve cache hits and branch
    // on a point of minimum degree. The key retains every edge.
    final int[] order = new int[n];
    for (int i = 0; i < n; ++i) {
      order[i] = i + 64 * (n - Long.bitCount(graph[i]));
    }
    Arrays.sort(order);
    final long[] key = new long[n];
    for (int i = 0; i < n; ++i) {
      final long row = graph[order[i] % 64];
      for (int j = 0; j < n; ++j) {
        if ((row & (1L << (order[j] % 64))) != 0) {
          key[i] |= 1L << j;
        }
      }
    }
    final Z cached = mCache.get(key);
    if (cached != null) {
      return cached;
    }
    final long[] sub = Arrays.copyOf(key, n - 1);
    for (int i = 0; i < sub.length; ++i) {
      sub[i] &= ~(1L << (n - 1));
    }
    final Z result = partition(sub, key[n - 1]);
    mCache.put(key, result);
    return result;
  }

  @Override
  public Z next() {
    if (++mN > Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    final long[] graph = new long[mN];
    for (int i = 0; i < mN; ++i) {
      graph[i] = (-1L >>> (Long.SIZE - mN)) ^ (1L << i);
    }
    return count(graph);
  }
}
