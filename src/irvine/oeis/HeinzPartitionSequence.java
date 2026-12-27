package irvine.oeis;

import java.util.Arrays;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Filter positive integers by the partition of their prime indices.
 * @author Gregory Morse
 */
public class HeinzPartitionSequence extends Sequence1 {

  private final Predicate<int[]> mAccept;
  private long mN;

  /**
   * Construct a subsequence in Heinz order.
   * @param empty include the empty partition
   * @param accept predicate on nonempty partitions in decreasing order
   */
  protected HeinzPartitionSequence(final boolean empty, final Predicate<int[]> accept) {
    mN = empty ? 0 : 1;
    mAccept = accept;
  }

  static int[] partition(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] p = new int[Math.toIntExact(fs.bigOmega())];
    int k = p.length;
    for (final Z q : fs.toZArray()) {
      final int index = Functions.PRIME_PI.z(q).intValueExact();
      for (int j = 0; j < fs.getExponent(q); ++j) {
        p[--k] = index;
      }
    }
    return p;
  }

  @Override
  public Z next() {
    do {
      mN = Math.incrementExact(mN);
    } while (mN > 1 && !mAccept.test(partition(mN)));
    return Z.valueOf(mN);
  }

  /** Sum of the reciprocal factorials of the parts. */
  protected static Q reciprocalFactorialSum(final int[] p) {
    Q sum = Q.ZERO;
    for (final int k : p) {
      sum = sum.add(new Q(Z.ONE, Functions.FACTORIAL.z(k)));
    }
    return sum;
  }

  /** Sum of the parts. */
  protected static long sum(final int[] p) {
    return PartitionStatisticsSequence.sum(p);
  }

  /** Number of odd parts of the conjugate. */
  protected static long alternating(final int[] p) {
    return PartitionStatisticsSequence.alternating(p);
  }

  /** Number of even parts of the conjugate. */
  protected static long evenDual(final int[] p) {
    return p[0] - alternating(p);
  }

  /** Conjugate partition. */
  protected static int[] dual(final int[] p) {
    return IntegerPartition.dual(p);
  }

  /** Number of odd parts. */
  protected static long odd(final int[] p) {
    return Arrays.stream(p).filter(v -> (v & 1) != 0).count();
  }

  /** Number of even parts. */
  protected static long even(final int[] p) {
    return p.length - odd(p);
  }

  /** Product of parts, bounded by the Heinz number. */
  protected static long product(final int[] p) {
    long v = 1;
    for (final int k : p) {
      v *= k;
    }
    return v;
  }

  /** Compare the conjugate product without overflowing. */
  protected static boolean equalProducts(final int[] p) {
    long v = product(p);
    for (final int k : dual(p)) {
      if (v % k != 0) {
        return false;
      }
      v /= k;
    }
    return v == 1;
  }

  /** Least common multiple of the parts. */
  protected static long lcm(final int[] p) {
    long v = 1;
    for (final int k : p) {
      v = Functions.LCM.l(v, k);
    }
    return v;
  }

  /** Dyson rank. */
  protected static int rank(final int[] p) {
    return p[0] - p.length;
  }

  /** Test for a fixed point. */
  protected static boolean fixed(final int[] p) {
    for (int i = 0; i < p.length; ++i) {
      if (p[i] == i + 1) {
        return true;
      }
    }
    return false;
  }

  /** Test membership. */
  protected static boolean contains(final int[] p, final long k) {
    return Arrays.stream(p).anyMatch(v -> v == k);
  }

  /** Differences, optionally appending a final zero. */
  protected static int[] differences(final int[] p, final boolean append) {
    final int[] d = new int[append ? p.length : p.length - 1];
    for (int i = 1; i < p.length; ++i) {
      d[i - 1] = p[i] - p[i - 1];
    }
    if (append) {
      d[d.length - 1] = -p[p.length - 1];
    }
    return d;
  }

  /** Augmented differences. */
  protected static int[] augmented(final int[] p) {
    final int[] d = p.clone();
    for (int i = 1; i < p.length; ++i) {
      d[i - 1] -= p[i] - 1;
    }
    return d;
  }

  /** Check monotonicity in the given direction. */
  protected static boolean ordered(final int[] d, final boolean increasing, final boolean strict) {
    for (int i = 1; i < d.length; ++i) {
      if ((increasing ? d[i] < d[i - 1] : d[i] > d[i - 1]) || (strict && d[i] == d[i - 1])) {
        return false;
      }
    }
    return true;
  }

  /** Test for distinct values. */
  protected static boolean distinct(final int[] d) {
    return Arrays.stream(d).distinct().count() == d.length;
  }

  /** Compare consecutive first quotients by cross multiplication. */
  protected static boolean ratios(final int[] p, final int direction, final boolean strict) {
    for (int i = 2; i < p.length; ++i) {
      final int c = Long.compare((long) p[i] * p[i - 2], (long) p[i - 1] * p[i - 1]);
      if (direction == 0 ? c != 0 : c * direction < (strict ? 1 : 0)) {
        return false;
      }
    }
    return true;
  }
}
