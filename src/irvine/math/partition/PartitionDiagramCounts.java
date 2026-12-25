package irvine.math.partition;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts for fillings and vertical sections of Young diagrams.
 * @author Gregory Morse
 */
public final class PartitionDiagramCounts {

  private PartitionDiagramCounts() { }

  private static Z fill(final int[][] cells, final int[] inventory, final int row, final int col,
                        final boolean strictRows, final boolean strictColumns) {
    if (row == cells.length) {
      return Z.ONE;
    }
    if (col == cells[row].length) {
      return fill(cells, inventory, row + 1, 0, strictRows, strictColumns);
    }
    int lo = 0;
    if (col > 0) {
      lo = cells[row][col - 1] + (strictRows ? 1 : 0);
    }
    if (row > 0) {
      lo = Math.max(lo, cells[row - 1][col] + (strictColumns ? 1 : 0));
    }
    Z count = Z.ZERO;
    for (int j = lo; j < inventory.length; ++j) {
      if (inventory[j] != 0) {
        cells[row][col] = j;
        --inventory[j];
        count = count.add(fill(cells, inventory, row, col + 1, strictRows, strictColumns));
        ++inventory[j];
      }
    }
    return count;
  }

  /**
   * Count monotone fillings over all Young diagrams having the prescribed multiset of entries.
   * @param n Heinz number of the multiset
   * @param descending use decreasing instead of increasing entries
   * @param strictRows require strict rows
   * @param strictColumns require strict columns
   * @return count including one empty filling
   */
  public static Z fillings(final long n, final boolean descending, final boolean strictRows, final boolean strictColumns) {
    final Z[] entries = PrimeIndexProfiles.parts(Z.valueOf(n));
    if (entries.length == 0) {
      return Z.ONE;
    }
    final int[] counts = new int[entries.length];
    int m = 0;
    for (int j = 0; j < entries.length;) {
      int end = j + 1;
      while (end < entries.length && entries[j].equals(entries[end])) {
        ++end;
      }
      counts[m++] = end - j;
      j = end;
    }
    if (descending) {
      for (int j = 0; j < m / 2; ++j) {
        final int v = counts[j];
        counts[j] = counts[m - 1 - j];
        counts[m - 1 - j] = v;
      }
    }
    final int[] inventory = Arrays.copyOf(counts, m);
    final IntegerPartition shapes = new IntegerPartition(entries.length);
    Z sum = Z.ZERO;
    int[] shape;
    while ((shape = shapes.next()) != null) {
      final int[][] cells = Arrays.stream(shape).mapToObj(int[]::new).toArray(int[][]::new);
      sum = sum.add(fill(cells, inventory, 0, 0, strictRows, strictColumns));
    }
    return sum;
  }

  /**
   * Count partitions into unlabeled sections containing at most one cell per row.
   * @param shape Young diagram row lengths
   * @return number of vertical-section partitions
   */
  public static Z vertical(final int[] shape) {
    Z[] totals = {Z.ONE};
    for (final int r : shape) {
      final Z[] next = new Z[totals.length + r];
      Arrays.fill(next, Z.ZERO);
      for (int blocks = 0; blocks < totals.length; ++blocks) {
        if (!totals[blocks].isZero()) {
          Z injection = Z.ONE;
          for (int k = 0; k <= Math.min(r, blocks); ++k) {
            final int newBlocks = blocks + r - k;
            next[newBlocks] = next[newBlocks].add(totals[blocks].multiply(injection).multiply(Binomial.binomial(r, k)));
            injection = injection.multiply(blocks - k);
          }
        }
      }
      totals = next;
    }
    Z result = Z.ZERO;
    for (final Z t : totals) {
      result = result.add(t);
    }
    return result;
  }

  private static Z choose(final int[] shape, final int row, final int[] remaining, final int need, final int j,
                          final Map<String, Z> cache) {
    if (need == 0) {
      return restricted(shape, row + 1, remaining, cache);
    }
    Z result = Z.ZERO;
    for (int k = j; k <= remaining.length - need; ++k) {
      if (remaining[k] > 0) {
        --remaining[k];
        result = result.add(choose(shape, row, remaining, need - 1, k + 1, cache));
        ++remaining[k];
      }
    }
    return result;
  }

  private static Z restricted(final int[] shape, final int row, final int[] remaining, final Map<String, Z> cache) {
    if (row == shape.length) {
      return Z.ONE;
    }
    final int[] sorted = remaining.clone();
    Arrays.sort(sorted);
    final String key = Arrays.toString(sorted);
    Z result = cache.get(key);
    if (result == null) {
      result = choose(shape, row, sorted, shape[row], 0, cache);
      cache.put(key, result);
    }
    return result;
  }

  /**
   * Count vertical-section partitions with prescribed section sizes.
   * @param shape Young diagram row lengths
   * @param sizes section sizes
   * @return number of such section partitions
   */
  public static Z vertical(final int[] shape, final int[] sizes) {
    if (Arrays.stream(shape).sum() != Arrays.stream(sizes).sum()) {
      return Z.ZERO;
    }
    Z result = restricted(shape, 0, sizes, new HashMap<>());
    for (final int r : shape) {
      result = result.multiply(Functions.FACTORIAL.z(r));
    }
    final Map<Integer, Integer> count = new HashMap<>();
    for (final int s : sizes) {
      count.merge(s, 1, Integer::sum);
    }
    for (final int multiplicity : count.values()) {
      result = result.divide(Functions.FACTORIAL.z(multiplicity));
    }
    return result;
  }

  /**
   * Test whether the prescribed section sizes can occur, using Gale--Ryser.
   * @param shape Young diagram row lengths in decreasing order
   * @param sizes section sizes
   * @return true if the requisite zero-one incidence matrix exists
   */
  public static boolean feasible(final int[] shape, final int[] sizes) {
    int sum = 0;
    for (int k = 1; k <= shape.length; ++k) {
      sum += shape[k - 1];
      int bound = 0;
      for (final int s : sizes) {
        bound += Math.min(s, k);
      }
      if (sum > bound) {
        return false;
      }
    }
    return sum == Arrays.stream(sizes).sum();
  }
}
