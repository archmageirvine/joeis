package irvine.oeis;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Boundary distances and containing shapes of Ferrers diagrams.
 * @author Gregory Morse
 */
public final class FerrersStatistics {
  /** Statistic of the whole diagram. */
  public enum Mode { MINIMUM, MAXIMUM, STAIRCASE_GAP, SQUARE_GAP, FIRST_COLUMN, UNIQUE_FARTHEST, TWO_FARTHEST }

  private FerrersStatistics() {
  }

  /**
   * Recover the partition having the specified Heinz number.
   * @param n Heinz number
   * @return the row lengths in decreasing order
   */
  public static int[] fromHeinz(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    int total = 0;
    for (final Z p : primes) {
      total += fs.getExponent(p);
    }
    final int[] rows = new int[total];
    int used = 0;
    for (int j = primes.length - 1; j >= 0; --j) {
      final Z p = primes[j];
      final int next = used + fs.getExponent(p);
      Arrays.fill(rows, used, next, Functions.PRIME_PI.z(p).intValueExact());
      used = next;
    }
    return rows;
  }

  /**
   * Count cells by their Manhattan distance to the lower-right boundary.
   * @param part row lengths in decreasing order
   * @return the counts at positive distances, with index zero unused
   */
  public static int[] distanceCounts(final int[] part) {
    final int[] profile = new int[part.length + 1];
    final int[] bellman = new int[part.length == 0 ? 1 : part[0] + 1];
    for (int i = part.length - 1; i >= 0; --i) {
      for (int j = part[i] - 1; j >= 0; --j) {
        bellman[j] = 1 + Math.min(bellman[j], bellman[j + 1]);
        ++profile[bellman[j]];
      }
    }
    return profile;
  }

  /**
   * Count cells at the largest distance to the lower-right boundary.
   * @param part row lengths in decreasing order
   * @return the last part of the distance partition, or zero when empty
   */
  public static int lastDistanceCount(final int[] part) {
    final int[] counts = distanceCounts(part);
    int j = counts.length - 1;
    while (j > 0 && counts[j] == 0) {
      --j;
    }
    return counts[j];
  }

  /**
   * Compute the specified statistic.
   * @param part row lengths in decreasing order
   * @param mode statistic
   * @return its value
   */
  public static int value(final int[] part, final Mode mode) {
    if (mode == Mode.UNIQUE_FARTHEST) {
      return lastDistanceCount(part) == 1 ? 1 : 0;
    }
    if (mode == Mode.TWO_FARTHEST) {
      return lastDistanceCount(part) == 2 ? 1 : 0;
    }
    if (mode == Mode.SQUARE_GAP) {
      if (part.length == 0) {
        return 0;
      }
      int rank = 0;
      while (rank < part.length && part[rank] > rank) {
        ++rank;
      }
      return Math.max(part.length, part[0]) - rank;
    }
    int min = part.length;
    int max = part.length;
    for (int j = 0; j < part.length; ++j) {
      final int shifted = part[j] + j;
      min = Math.min(min, shifted);
      max = Math.max(max, shifted);
    }
    switch (mode) {
      case MINIMUM:
        return min;
      case MAXIMUM:
        return max;
      case FIRST_COLUMN:
        return part.length != 0 && part[0] == max ? max : 0;
      default:
        return max - min;
    }
  }

  /**
   * Count partitions of a given size by their statistic.
   * @param n partition size
   * @param mode statistic
   * @return row of counts indexed by statistic
   */
  public static Z[] distribution(final int n, final Mode mode) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] part;
    while ((part = partitions.next()) != null) {
      final int k = value(part, mode);
      counts[k] = counts[k].add(1);
    }
    return counts;
  }

  /**
   * Sum the statistic over all partitions of the size.
   * @param n partition size
   * @param mode statistic
   * @return total
   */
  public static Z total(final int n, final Mode mode) {
    Z result = Z.ZERO;
    final Z[] row = distribution(n, mode);
    for (int k = 1; k < row.length; ++k) {
      result = result.add(row[k].multiply(k));
    }
    return result;
  }
}
