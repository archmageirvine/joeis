package irvine.oeis.games;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Connected vertex subsets by size, modulo a permutation group.
 * @author Gregory Morse
 */
final class ConnectedSubsets {

  private ConnectedSubsets() { }

  // Each component is represented by its neighbors among the undecided vertices.
  // A selected vertex joins exactly the components whose masks contain it.
  private static void extend(final Map<List<Long>, long[]> next, final long[] totals, final long[] adj,
                             final Map.Entry<List<Long>, long[]> state, final long selected, final long remaining) {
    final List<Long> parts = new ArrayList<>(state.getKey());
    for (long bits = selected; bits != 0; bits &= bits - 1) {
      final long bit = Long.lowestOneBit(bits);
      long neighbors = adj[Long.numberOfTrailingZeros(bit)];
      for (int j = parts.size() - 1; j >= 0; --j) {
        if ((parts.get(j) & bit) != 0) {
          neighbors |= parts.remove(j);
        }
      }
      parts.add(neighbors);
    }
    for (int j = 0; j < parts.size(); ++j) {
      parts.set(j, parts.get(j) & remaining);
    }
    final long[] target;
    if (parts.contains(0L)) {
      // A closed component forces every remaining vertex to be absent.
      if (parts.size() > 1) {
        return;
      }
      target = totals;
    } else {
      Collections.sort(parts);
      target = next.computeIfAbsent(parts, k -> new long[totals.length]);
    }
    final int shift = Long.bitCount(selected);
    final long[] counts = state.getValue();
    for (int k = 0; k + shift < counts.length; ++k) {
      target[k + shift] += counts[k];
    }
  }

  private static long neighbors(final long[] adj, final long set) {
    long res = 0;
    for (long bits = set; bits != 0; bits &= bits - 1) {
      res |= adj[Long.numberOfTrailingZeros(bits)];
    }
    return res;
  }

  private static void fixed(final long[] adj, final int[] p, final long[] totals) {
    long remaining = (1L << p.length) - 1;
    final List<Long> cycles = new ArrayList<>();
    long unseen = remaining;
    while (unseen != 0) {
      final int first = Long.numberOfTrailingZeros(unseen);
      int i = first;
      long cycle = 0;
      do {
        cycle |= 1L << i;
        i = p[i];
      } while (i != first);
      unseen ^= cycle;
      cycles.add(cycle);
    }
    Map<List<Long>, long[]> states = new HashMap<>();
    final long[] empty = new long[totals.length];
    empty[0] = 1;
    states.put(Collections.emptyList(), empty);
    long boundary = 0;
    while (!cycles.isEmpty()) {
      // Decide whole permutation cycles, keeping the boundary small.
      int best = 0;
      int score = Integer.MAX_VALUE;
      for (int j = 0; j < cycles.size(); ++j) {
        final long c = cycles.get(j);
        final int cost = Long.bitCount((boundary | neighbors(adj, c)) & remaining & ~c);
        if (cost < score) {
          best = j;
          score = cost;
        }
      }
      final long cycle = cycles.remove(best);
      remaining ^= cycle;
      boundary = (boundary | neighbors(adj, cycle)) & remaining;
      final Map<List<Long>, long[]> next = new HashMap<>();
      for (final Map.Entry<List<Long>, long[]> state : states.entrySet()) {
        extend(next, totals, adj, state, 0, remaining);
        extend(next, totals, adj, state, cycle, remaining);
      }
      states = next;
    }
  }

  private static boolean preservesEdges(final long[] adj, final int[] p) {
    long seen = 0;
    for (int i = 0; i < p.length; ++i) {
      seen |= 1L << p[i];
      long neighbors = 0;
      for (long t = adj[i]; t != 0; t &= t - 1) {
        neighbors |= 1L << p[Long.numberOfTrailingZeros(t)];
      }
      if (neighbors != adj[p[i]]) {
        return false;
      }
    }
    return Long.bitCount(seen) == p.length;
  }

  static long[] orbits(final long[] adj, final List<int[]> sym) {
    final long[] counts = new long[adj.length + 1];
    for (final int[] p : sym) {
      assert preservesEdges(adj, p);
      fixed(adj, p, counts);
    }
    counts[0] = 1;
    for (int k = 1; k < counts.length; ++k) {
      assert counts[k] % sym.size() == 0;
      counts[k] /= sym.size();
    }
    return counts;
  }
}
