package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Conditions on the prime indices of an integer, counted with multiplicity.
 * As in the underlying partition, the largest index is stored first.
 * @author Gregory Morse
 */
public class PrimeIndexPredicateSequence extends HeinzPartitionSequence {

  /**
   * Construct the sequence.
   * @param empty include the integer 1
   * @param accept predicate on nonempty partitions
   */
  protected PrimeIndexPredicateSequence(final boolean empty, final Predicate<int[]> accept) {
    super(empty, accept);
  }

  /** Prime indices of a part, with multiplicities. */
  protected static int[] indices(final int n) {
    return n == 1 ? new int[0] : partition(n);
  }

  /** Twice the median. */
  protected static long median2(final int[] p) {
    return PartitionStatisticsSequence.median2(p);
  }

  /** Unique mode, or zero in case of a tie. */
  protected static int mode(final int[] p) {
    return PartitionStatisticsSequence.mode(p);
  }

  /** Multiplicities of the distinct indices in decreasing index order. */
  protected static int[] runs(final int[] p) {
    return PartitionStatisticsSequence.runs(p);
  }

  /** Run sums in increasing order of prime index. */
  protected static int[] runSums(final int[] p) {
    final int[] r = runs(p);
    for (int i = 0, j = 0; i < r.length; ++i) {
      final int count = r[i];
      r[i] = Math.multiplyExact(count, p[j]);
      j += count;
    }
    for (int i = 0, j = r.length - 1; i < j; ++i, --j) {
      final int t = r[i];
      r[i] = r[j];
      r[j] = t;
    }
    return r;
  }

  /** Test primality. */
  protected static boolean prime(final long n) {
    return Z.valueOf(n).isPrime();
  }

  /** Test whether an index is squarefree. */
  protected static boolean squareFree(final int n) {
    return Functions.MOBIUS.i(n) != 0;
  }

  /** Test whether a positive index is a factorial. */
  protected static boolean factorial(final int n) {
    long v = 1;
    for (int k = 2; v < n; ++k) {
      v *= k;
    }
    return v == n;
  }

  /** Product in alternate positions starting at the given zero-based position. */
  protected static long alternateProduct(final int[] p, final int start) {
    long v = 1;
    for (int j = start; j < p.length; j += 2) {
      v *= p[j];
    }
    return v;
  }

  /** Test whether the distinct indices are closed under taking divisors. */
  protected static boolean divisorClosed(final int[] p) {
    for (final int v : p) {
      for (int k = 1; k <= v / k; ++k) {
        if (v % k == 0 && (!contains(p, k) || !contains(p, v / k))) {
          return false;
        }
      }
    }
    return true;
  }

  /** Test whether consecutive sums can come from an increasing sequence with fixed first term. */
  protected static boolean increasing(final int[] p, final int first, final int shift, final boolean strict) {
    long v = first;
    for (int j = p.length - 1; j >= 0; --j) {
      final long next = (long) p[j] + shift - v;
      if (next < v || (strict && next == v)) {
        return false;
      }
      v = next;
    }
    return true;
  }

  /** Test consecutive sums for any weakly increasing sequence with the given lower bound. */
  protected static boolean possible(final int[] p, final int min) {
    // At each step the next value ranges over a reflected interval.
    int lo = min;
    int hi = p[p.length - 1];
    for (int j = p.length - 1; j >= 0; --j) {
      hi = Math.min(hi, p[j] / 2);
      if (hi < lo) {
        return false;
      }
      final int next = p[j] - hi;
      hi = p[j] - lo;
      lo = next;
    }
    return true;
  }
}
