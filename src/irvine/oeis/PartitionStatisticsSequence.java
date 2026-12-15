package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;

/**
 * Statistics of the parts of an integer partition.
 * @author Gregory Morse
 */
public class PartitionStatisticsSequence extends PartitionPredicateSequence {

  /**
   * Construct the sequence.
   * @param offset initial index
   * @param empty whether to include the empty partition
   * @param predicate test on the nonempty partitions
   */
  protected PartitionStatisticsSequence(final int offset, final boolean empty, final Predicate<int[]> predicate) {
    super(offset, empty, predicate);
  }

  /** Whether the parts are distinct. */
  protected static boolean strict(final int[] p) {
    for (int j = 1; j < p.length; ++j) {
      if (p[j] == p[j - 1]) {
        return false;
      }
    }
    return true;
  }

  /** Sum of the parts. */
  protected static long sum(final int[] p) {
    long sum = 0;
    for (final int v : p) {
      sum += v;
    }
    return sum;
  }

  /** Sum of squares. */
  protected static long squares(final int[] p) {
    long sum = 0;
    for (final int v : p) {
      sum += (long) v * v;
    }
    return sum;
  }

  /** Compare the population standard deviation with an integer without rounding. */
  protected static int deviation(final int[] p, final int k) {
    final long s = sum(p);
    final long t = (long) k * p.length;
    final long q = squares(p);
    if (t <= Integer.MAX_VALUE && q <= Long.MAX_VALUE / p.length) {
      return Long.compare(p.length * q, s * s + t * t);
    }
    return Z.valueOf(q).multiply(p.length).compareTo(Z.valueOf(s).square().add(Z.valueOf(t).square()));
  }

  /** Twice the median of a sorted array. */
  protected static long median2(final int[] p) {
    return (long) p[p.length / 2] + p[(p.length - 1) / 2];
  }

  /** Whether mean and median agree. */
  protected static boolean centered(final int[] p) {
    return 2 * sum(p) == median2(p) * p.length;
  }

  /** Unique mode, or zero in the event of a tie. */
  protected static int mode(final int[] p) {
    int mode = 0;
    int max = 0;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      if (i - start >= max) {
        mode = i - start == max ? 0 : p[start];
        max = i - start;
      }
    }
    return mode;
  }

  /** Whether a mode equals the mean. */
  protected static boolean modalMean(final int[] p) {
    final long s = sum(p);
    return s % p.length == 0 && PartitionUtils.count(p, (int) (s / p.length)) == multiplicity(p, true);
  }

  /** Distinct parts, in decreasing order. */
  protected static int[] distinct(final int[] p) {
    final int[] d = new int[PartitionUtils.distinctCount(p)];
    int j = 0;
    for (int i = 0; i < p.length; ++i) {
      if (i == 0 || p[i - 1] != p[i]) {
        d[j++] = p[i];
      }
    }
    return d;
  }

  /** Compare the mean with the mean of the distinct parts. */
  protected static int compareMeans(final int[] p) {
    final int[] d = distinct(p);
    return Long.compare(sum(p) * d.length, sum(d) * p.length);
  }

  /** Multiplicities in decreasing part order. */
  protected static int[] runs(final int[] p) {
    final int[] counts = new int[PartitionUtils.distinctCount(p)];
    int j = -1;
    for (int i = 0; i < p.length; ++i) {
      if (i == 0 || p[i] != p[i - 1]) {
        ++j;
      }
      ++counts[j];
    }
    return counts;
  }

  /** Twice the median of the multiplicities. */
  protected static long runMedian2(final int[] p) {
    final int[] r = runs(p);
    Arrays.sort(r);
    return median2(r);
  }

  /** Alternating sum starting with a positive largest part. */
  protected static long alternating(final int[] p) {
    long sum = 0;
    for (int i = 0; i < p.length; ++i) {
      sum += (i & 1) == 0 ? p[i] : -p[i];
    }
    return sum;
  }

  /** Whether the least part divides every part. */
  protected static boolean leastDivides(final int[] p) {
    for (final int v : p) {
      if (v % p[p.length - 1] != 0) {
        return false;
      }
    }
    return true;
  }

  /** Whether the greatest part is divisible by every part. */
  protected static boolean greatestMultiple(final int[] p) {
    for (final int v : p) {
      if (p[0] % v != 0) {
        return false;
      }
    }
    return true;
  }
}
