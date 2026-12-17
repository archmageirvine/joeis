package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.math.partition.PartitionUtils;

/**
 * Count partitions with restrictions on differences between adjacent parts.
 * @author Gregory Morse
 */
public class PartitionDifferenceSequence extends PartitionPredicateSequence {

  /**
   * Construct the sequence.
   * @param offset initial index
   * @param empty whether to include the empty partition
   * @param predicate test on nonempty partitions
   */
  protected PartitionDifferenceSequence(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  private static int gap(final int[] p, final int i, final boolean augmented) {
    return i + 1 == p.length ? p[i] : p[i] - p[i + 1] + (augmented ? 1 : 0);
  }

  /** Test for a proper period of the difference word. */
  protected static boolean periodic(final int[] p, final boolean augmented) {
    final int n = augmented ? p.length : p.length - 1;
    for (int d = 1; d <= n / 2; ++d) {
      if (n % d == 0) {
        int i = d;
        while (i < n && gap(p, i, augmented) == gap(p, i - d, augmented)) {
          ++i;
        }
        if (i == n) {
          return true;
        }
      }
    }
    return false;
  }

  /** Test whether every positive gap is present, optionally with its multiplicity. */
  protected static boolean containsGaps(final int[] p, final boolean multiplicities) {
    for (int i = 1; i < p.length; ++i) {
      final int d = p[i - 1] - p[i];
      if (d != 0) {
        if (!PartitionUtils.isPart(p, d)) {
          return false;
        }
        if (multiplicities) {
          int needed = 1;
          for (int j = 1; j < i; ++j) {
            if (p[j - 1] - p[j] == d) {
              ++needed;
            }
          }
          if (PartitionUtils.count(p, d) < needed) {
            return false;
          }
        }
      }
    }
    return true;
  }

  /** Test for a repeated gap, including zero. */
  protected static boolean repeated(final int[] p) {
    for (int i = 1; i < p.length; ++i) {
      for (int j = 1; j < i; ++j) {
        if (p[i - 1] - p[i] == p[j - 1] - p[j]) {
          return true;
        }
      }
    }
    return false;
  }

  /** Compare the means using the telescoping sum of the gaps. */
  protected static boolean equalMeans(final int[] p) {
    long sum = 0;
    for (final int part : p) {
      sum += part;
    }
    return p.length > 1 && sum * (p.length - 1) == (long) p.length * (p[0] - p[p.length - 1]);
  }

  /** Test the median after extending the partition by zero at one end. */
  protected static boolean integralMedian(final int[] p, final boolean prepend) {
    if ((p.length & 1) != 0) {
      return true;
    }
    final int[] gaps = new int[p.length];
    for (int i = 1; i < p.length; ++i) {
      gaps[i - 1] = p[i - 1] - p[i];
    }
    gaps[p.length - 1] = prepend ? -p[0] : p[p.length - 1];
    Arrays.sort(gaps);
    return ((gaps[p.length / 2] ^ gaps[p.length / 2 - 1]) & 1) == 0;
  }

  /** Test for a zero median among the second differences. */
  protected static boolean zeroMedian(final int[] p) {
    if (p.length < 3) {
      return false;
    }
    final int[] second = new int[p.length - 2];
    for (int i = 0; i < second.length; ++i) {
      second[i] = (p[i] - p[i + 1]) - (p[i + 1] - p[i + 2]);
    }
    Arrays.sort(second);
    return second[(second.length - 1) / 2] == -second[second.length / 2];
  }
}
