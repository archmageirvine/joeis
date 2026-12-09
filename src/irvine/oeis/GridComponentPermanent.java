package irvine.oeis;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts grid permutations using independent bipartite components and active target intervals.
 * @author Gregory Morse
 */
final class GridComponentPermanent {

  private GridComponentPermanent() {
  }

  private static int root(final int[] parent, final int v) {
    int u = v;
    while (parent[u] != u) {
      parent[u] = parent[parent[u]];
      u = parent[u];
    }
    return u;
  }

  private static void join(final int[] parent, final int[] size, final int u, final int v) {
    int a = root(parent, u);
    int b = root(parent, v);
    if (a == b) {
      return;
    }
    if (size[a] < size[b]) {
      final int c = a;
      a = b;
      b = c;
    }
    parent[b] = a;
    size[a] += size[b];
  }

  private static long key(final int source, final int rows, final int columns, final boolean transpose, final int shear) {
    final int r = source / columns;
    final int c = source % columns;
    return transpose ? ((long) r + (long) shear * c) * columns + c
      : ((long) c + (long) shear * r) * rows + r;
  }

  private static final class Plan {
    private final Integer[] mOrder;
    private final int[] mLast;
    private final int mPeak;
    private final long mArea;

    private Plan(final List<Integer> sources, final int[][] edges, final Comparator<Integer> order) {
      mOrder = sources.toArray(new Integer[0]);
      Arrays.sort(mOrder, order);
      final int[] first = new int[edges.length];
      Arrays.fill(first, -1);
      mLast = new int[edges.length];
      for (int i = 0; i < mOrder.length; ++i) {
        for (final int target : edges[mOrder[i]]) {
          if (first[target] < 0) {
            first[target] = i;
          }
          mLast[target] = i;
        }
      }
      final int[] difference = new int[mOrder.length + 1];
      for (int target = 0; target < first.length; ++target) {
        if (first[target] >= 0) {
          ++difference[first[target]];
          --difference[mLast[target] + 1];
        }
      }
      int phase = 0;
      int max = 0;
      long total = 0;
      for (final int change : difference) {
        phase += change;
        max = Math.max(max, phase);
        total += phase;
      }
      mPeak = max;
      mArea = total;
    }

    private Z count(final int[][] edges) {
      final int[] bitByTarget = new int[edges.length];
      Arrays.fill(bitByTarget, -1);
      final BitSet activeBits = new BitSet();
      Map<BigInteger, Z> counts = Map.of(BigInteger.ZERO, Z.ONE);
      for (int i = 0; i < mOrder.length; ++i) {
        BigInteger choices = BigInteger.ZERO;
        BigInteger expired = BigInteger.ZERO;
        for (final int target : edges[mOrder[i]]) {
          if (bitByTarget[target] < 0) {
            final int bit = activeBits.nextClearBit(0);
            activeBits.set(bit);
            bitByTarget[target] = bit;
          }
          final int bit = bitByTarget[target];
          choices = choices.setBit(bit);
          if (mLast[target] == i) {
            expired = expired.setBit(bit);
          }
        }
        for (final int target : edges[mOrder[i]]) {
          if (mLast[target] == i) {
            activeBits.clear(bitByTarget[target]);
          }
        }
        final Map<BigInteger, Z> next = new HashMap<>();
        for (final Map.Entry<BigInteger, Z> e : counts.entrySet()) {
          final BigInteger used = e.getKey();
          final BigInteger missing = expired.andNot(used);
          if (missing.signum() != 0 && missing.bitCount() != 1) {
            continue; // One source cannot finish two unfilled targets.
          }
          final BigInteger retained = used.andNot(expired);
          if (missing.signum() != 0) {
            next.merge(retained, e.getValue(), Z::add);
          } else {
            BigInteger free = choices.andNot(used);
            while (free.signum() != 0) {
              final int bit = free.getLowestSetBit();
              next.merge(retained.setBit(bit), e.getValue(), Z::add);
              free = free.clearBit(bit);
            }
          }
        }
        counts = next;
        if (counts.isEmpty()) {
          return Z.ZERO;
        }
      }
      return counts.getOrDefault(BigInteger.ZERO, Z.ZERO);
    }
  }

  private static Plan plan(final int rows, final int columns, final List<Integer> sources, final int[][] edges) {
    Plan best = null;
    for (final boolean transpose : new boolean[] {false, true}) {
      for (int shear = -2; shear <= 2; ++shear) {
        final int s = shear;
        final Plan next = new Plan(sources, edges, Comparator.comparingLong(v -> key(v, rows, columns, transpose, s)));
        if (best == null || next.mPeak < best.mPeak || next.mPeak == best.mPeak && next.mArea < best.mArea) {
          best = next;
        }
      }
    }
    return best;
  }

  static Z count(final int rows, final int columns, final int[][] moves) {
    final int cells = Math.multiplyExact(rows, columns);
    final int[][] edges = new int[cells][];
    final int vertices = Math.multiplyExact(2, cells);
    final int[] parent = new int[vertices];
    final int[] size = new int[vertices];
    for (int v = 0; v < vertices; ++v) {
      parent[v] = v;
      size[v] = 1;
    }
    for (int source = 0; source < cells; ++source) {
      final int r = source / columns;
      final int c = source % columns;
      final int[] targets = Arrays.stream(moves)
        .filter(m -> m[0] >= -r && m[0] < rows - r && m[1] >= -c && m[1] < columns - c)
        .mapToInt(m -> (r + m[0]) * columns + c + m[1]).distinct().toArray();
      if (targets.length == 0) {
        return Z.ZERO;
      }
      edges[source] = targets;
      for (final int target : targets) {
        join(parent, size, source, cells + target);
      }
    }
    final Map<Integer, List<Integer>> components = new LinkedHashMap<>();
    final int[] targets = new int[vertices];
    for (int v = 0; v < cells; ++v) {
      components.computeIfAbsent(root(parent, v), k -> new ArrayList<>()).add(v);
      ++targets[root(parent, cells + v)];
    }
    Z result = Z.ONE;
    for (final Map.Entry<Integer, List<Integer>> e : components.entrySet()) {
      if (e.getValue().size() != targets[e.getKey()]) {
        return Z.ZERO;
      }
      result = result.multiply(plan(rows, columns, e.getValue(), edges).count(edges));
      if (result.isZero()) {
        return Z.ZERO;
      }
    }
    return result;
  }
}
