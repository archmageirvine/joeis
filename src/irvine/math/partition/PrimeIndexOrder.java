package irvine.math.partition;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Statistics of the ordered prime indices of an integer.
 * @author Gregory Morse
 */
public final class PrimeIndexOrder {

  /** Sign and weight patterns for alternating sums. */
  public enum Alternating {
    /** Alternation in ascending order. */
    STANDARD,
    /** Alternation after reversing the parts. */
    REVERSED,
    /** Signs +,+,-,- repeated. */
    HALF,
    /** Signs +,-,-,+ repeated. */
    SKEW,
    /** Alternation weighted by the one-based position. */
    WEIGHTED,
    /** Alternation with weights in decreasing order. */
    REVERSE_WEIGHTED
  }

  private final Z[] mRuns;
  private final int[] mLength;
  private final Z[] mParts;
  private final Z mWeight;

  /**
   * Recover the prime indices in ascending order, with their multiplicities.
   * @param n Heinz number
   */
  public PrimeIndexOrder(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    mRuns = new Z[primes.length];
    mLength = new int[primes.length];
    mParts = new Z[Math.toIntExact(fs.bigOmega())];
    Z total = Z.ZERO;
    int from = 0;
    for (int j = 0; j < mRuns.length; ++j) {
      final Z rank = Functions.PRIME_PI.z(primes[j]);
      final int length = fs.getExponent(primes[j]);
      mRuns[j] = rank;
      mLength[j] = length;
      Arrays.fill(mParts, from, from + length, rank);
      from += length;
      total = total.add(rank.multiply(length));
    }
    mWeight = total;
  }

  /**
   * Return the total of all prime indices.
   * @return the sum with multiplicity
   */
  public Z weight() {
    return mWeight;
  }

  /**
   * Compute an alternating sum.
   * @param mode order, sign pattern, and weight convention
   * @return the sum
   */
  public Z alternating(final Alternating mode) {
    Z total = Z.ZERO;
    for (int j = 0; j < mParts.length; ++j) {
      final Z p = mParts[mode == Alternating.REVERSED ? mParts.length - 1 - j : j];
      final Z term;
      final boolean subtract;
      switch (mode) {
        case HALF:
          term = p;
          subtract = (j & 2) != 0;
          break;
        case SKEW:
          term = p;
          subtract = (j & 3) == 1 || (j & 3) == 2;
          break;
        case WEIGHTED:
          term = p.multiply(j + 1L);
          subtract = (j & 1) != 0;
          break;
        case REVERSE_WEIGHTED:
          term = p.multiply(mParts.length - j);
          subtract = (j & 1) != 0;
          break;
        default:
          term = p;
          subtract = (j & 1) != 0;
          break;
      }
      total = subtract ? total.subtract(term) : total.add(term);
    }
    return total;
  }

  /**
   * Find the greatest alternating partial sum, using zero as the initial value.
   * @return the maximum
   */
  public Z maximumPartialAlternating() {
    Z max = Z.ZERO;
    Z partial = Z.ZERO;
    for (final Z p : mParts) {
      partial = p.subtract(partial);
      max = max.max(partial);
    }
    return max;
  }

  /**
   * Compute the sum with zero-based position weights.
   * @param reversed put the parts in descending order before weighting
   * @return the weighted sum
   */
  public Z positionWeighted(final boolean reversed) {
    Z total = Z.ZERO;
    for (int j = 0; j < mParts.length; ++j) {
      total = total.add(mParts[j].multiply(reversed ? mParts.length - 1 - j : j));
    }
    return total;
  }

  /**
   * Compute the total of one half of the list.
   * @param right select the right half
   * @param inclusive include the middle item when the length is odd
   * @return the sum
   */
  public Z half(final boolean right, final boolean inclusive) {
    final int size = (mParts.length + (inclusive ? 1 : 0)) / 2;
    final int from = right ? mParts.length - size : 0;
    Z total = Z.ZERO;
    for (int j = from; j < from + size; ++j) {
      total = total.add(mParts[j]);
    }
    return total;
  }

  /**
   * Test whether a nonempty prefix has half the total weight.
   * @return true if the split exists
   */
  public boolean balancedPrefix() {
    if (mWeight.isOdd() || mWeight.isZero()) {
      return false;
    }
    final Z target = mWeight.divide2();
    Z partial = Z.ZERO;
    for (final Z p : mParts) {
      partial = partial.add(p);
      final int cmp = partial.compareTo(target);
      if (cmp >= 0) {
        return cmp == 0;
      }
    }
    return false;
  }

  /**
   * Find an extremal total among the runs of equal indices.
   * @param greatest true for the greatest total, false for the least
   * @return extremum, or zero when there is no run
   */
  public Z runExtremum(final boolean greatest) {
    Z best = Z.ZERO;
    for (int j = 0; j < mRuns.length; ++j) {
      final Z total = mRuns[j].multiply(mLength[j]);
      best = greatest ? best.max(total) : best.isZero() ? total : best.min(total);
    }
    return best;
  }

  /**
   * Replace each distinct part by the extremal part of the same multiplicity and sum.
   * @param greatest use the greatest part instead of the least
   * @return total of the selected representatives, one per distinct part
   */
  public Z multiplicityExtremum(final boolean greatest) {
    final Map<Integer, Z> best = new HashMap<>();
    for (int j = 0; j < mRuns.length; ++j) {
      best.merge(mLength[j], mRuns[j], greatest ? Z::max : Z::min);
    }
    Z total = Z.ZERO;
    for (final int e : mLength) {
      total = total.add(best.get(e));
    }
    return total;
  }

  /**
   * Sum the minima of maximal strictly increasing runs.
   * @return the total
   */
  public Z increasingRunMinima() {
    Z total = mParts.length == 0 ? Z.ZERO : mParts[0];
    for (int j = 0; j < mRuns.length; ++j) {
      total = total.add(mRuns[j].multiply(mLength[j] - 1L));
    }
    return total;
  }

  /**
   * Test whether the distinct prime-power divisors have distinct weights.
   * @return true if their weights are all distinct
   */
  public boolean distinctPrimePowerWeights() {
    final Set<Z> seen = new HashSet<>();
    for (int j = 0; j < mRuns.length; ++j) {
      for (int e = 1; e <= mLength[j]; ++e) {
        if (!seen.add(mRuns[j].multiply(e))) {
          return false;
        }
      }
    }
    return true;
  }

  /**
   * Test whether two distinct semiprime divisors have equal weights.
   * @return true if a repeated weight occurs
   */
  public boolean repeatedSemiprimeWeight() {
    final Set<Z> seen = new HashSet<>();
    for (int i = 0; i < mRuns.length; ++i) {
      for (int j = mLength[i] >= 2 ? i : i + 1; j < mRuns.length; ++j) {
        if (!seen.add(mRuns[i].add(mRuns[j]))) {
          return true;
        }
      }
    }
    return false;
  }

  /**
   * Sum the two greatest indices, counting repetitions.
   * @return the sum, or zero if there are fewer than two parts
   */
  public Z greatestTwo() {
    return mParts.length < 2 ? Z.ZERO : mParts[mParts.length - 1].add(mParts[mParts.length - 2]);
  }
}
