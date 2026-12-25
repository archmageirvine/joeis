package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * Outcomes and maximal chains in the refinement order of integer partitions.
 * @author Gregory Morse
 */
public class PartitionCoarsenings extends HeinzWords {

  /** Statistic of the refinement order. */
  protected enum Mode {
    /** Number of distinct refinements, including the input. */
    REFINEMENTS,
    /** Number of distinct coarsenings, including the input. */
    COARSENINGS,
    /** Number of maximal chains upward. */
    UP,
    /** Number of maximal chains downward. */
    DOWN
  }

  /**
   * Choose the statistic of each partition.
   * @param mode statistic of the refinement order
   */
  protected PartitionCoarsenings(final Mode mode) {
    super(p -> count(p, mode));
  }

  private static Set<List<Integer>> neighbors(final List<Integer> p, final boolean down) {
    final Set<List<Integer>> result = new HashSet<>();
    for (int i = 0; i < p.size(); ++i) {
      final int x = p.get(i);
      if (i > 0 && x == p.get(i - 1)) {
        continue;
      }
      if (down) {
        for (int j = 1; j <= x / 2; ++j) {
          final List<Integer> q = new ArrayList<>(p);
          q.remove(i);
          q.add(j);
          q.add(x - j);
          q.sort(Integer::compareTo);
          result.add(q);
        }
      } else {
        for (int j = i + 1; j < p.size(); ++j) {
          if (j > i + 1 && p.get(j).equals(p.get(j - 1))) {
            continue;
          }
          final List<Integer> q = new ArrayList<>(p);
          q.add(q.remove(j) + q.remove(i));
          q.sort(Integer::compareTo);
          result.add(q);
        }
      }
    }
    return result;
  }

  private static Z chains(final List<Integer> p, final boolean down, final Map<List<Integer>, Z> cache) {
    final Z cached = cache.get(p);
    if (cached != null) {
      return cached;
    }
    final Set<List<Integer>> next = neighbors(p, down);
    Z total = next.isEmpty() ? Z.ONE : Z.ZERO;
    for (final List<Integer> q : next) {
      total = total.add(chains(q, down, cache));
    }
    cache.put(p, total);
    return total;
  }

  private static void closure(final List<Integer> p, final Set<List<Integer>> visited, final boolean down) {
    if (visited.add(p)) {
      for (final List<Integer> q : neighbors(p, down)) {
        closure(q, visited, down);
      }
    }
  }

  /**
   * List Heinz numbers of all refinements in numeric order.
   * @param p the original partition
   * @return the encoded refinements
   */
  public static Z[] refinementRow(final int[] p) {
    final List<Integer> start = new ArrayList<>(p.length);
    Arrays.stream(p).sorted().forEach(start::add);
    final Set<List<Integer>> visited = new HashSet<>();
    closure(start, visited, true);
    final Z[] result = new Z[visited.size()];
    int k = 0;
    for (final List<Integer> q : visited) {
      Z n = Z.ONE;
      for (final int part : q) {
        n = n.multiply(Functions.PRIME.z(part));
      }
      result[k++] = n;
    }
    Arrays.sort(result);
    return result;
  }

  private static Z count(final int[] p, final Mode mode) {
    final List<Integer> parts = new ArrayList<>(p.length);
    Arrays.stream(p).sorted().forEach(parts::add);
    if (mode == Mode.COARSENINGS) {
      if (p.length == 0 || p[0] == p[p.length - 1]) {
        return Functions.PARTITIONS.z(p.length);
      }
      final Set<List<Integer>> visited = new HashSet<>();
      closure(parts, visited, false);
      return Z.valueOf(visited.size());
    }
    if (mode == Mode.REFINEMENTS) {
      if (p.length <= 1 || p[1] == 1) {
        return p.length == 0 ? Z.ONE : Functions.PARTITIONS.z(p[0]);
      }
      final Set<List<Integer>> visited = new HashSet<>();
      closure(parts, visited, true);
      return Z.valueOf(visited.size());
    }
    return p.length == 0 ? Z.ZERO : chains(parts, mode == Mode.DOWN, new HashMap<>());
  }
}
