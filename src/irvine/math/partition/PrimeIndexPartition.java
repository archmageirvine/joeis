package irvine.math.partition;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * The integer partition whose Heinz number is a given positive integer.
 * @author Gregory Morse
 */
public final class PrimeIndexPartition {

  /** Relations on two parts written in ascending order. */
  public enum Relation {
    /** The parts have greatest common divisor one. */
    COPRIME,
    /** The parts have greatest common divisor greater than one. */
    NONCOPRIME,
    /** The smaller part does not divide the larger one. */
    INDIVISIBLE,
    /** The smaller part divides the larger one. */
    DIVIDES
  }

  private final Z mValue;
  private final Z[] mPrimes;
  private final int[] mMultiplicities;
  private final int mLength;
  private Z[] mParts;

  /**
   * Recover the factorization of a Heinz number, deferring prime-counting until needed.
   * @param n Heinz number
   */
  public PrimeIndexPartition(final Z n) {
    mValue = n;
    final FactorSequence fs = Jaguar.factor(n);
    mPrimes = fs.toZArray();
    mMultiplicities = new int[mPrimes.length];
    int total = 0;
    for (int j = 0; j < mPrimes.length; ++j) {
      mMultiplicities[j] = fs.getExponent(mPrimes[j]);
      total = Math.addExact(total, mMultiplicities[j]);
    }
    mLength = total;
  }

  private Z[] parts() {
    if (mParts == null) {
      mParts = new Z[mPrimes.length];
      for (int j = 0; j < mPrimes.length; ++j) {
        mParts[j] = Functions.PRIME_PI.z(mPrimes[j]);
      }
    }
    return mParts;
  }

  /**
   * Return the Heinz number.
   * @return the number
   */
  public Z value() {
    return mValue;
  }

  /**
   * Count parts including repetitions.
   * @return partition length
   */
  public int length() {
    return mLength;
  }

  /**
   * Count distinct parts.
   * @return number of distinct parts
   */
  public int distinct() {
    return mPrimes.length;
  }

  /**
   * Test whether the partition contains the part one.
   * @return true if it contains one
   */
  public boolean containsOne() {
    return mValue.isEven();
  }

  /**
   * Compute the sum of all parts.
   * @return partition weight
   */
  public Z weight() {
    final Z[] p = parts();
    Z result = Z.ZERO;
    for (int j = 0; j < p.length; ++j) {
      result = result.add(p[j].multiply(mMultiplicities[j]));
    }
    return result;
  }

  /**
   * Compute the greatest common divisor of the shifted parts.
   * @param shift shift added to each part
   * @return greatest common divisor, zero for an empty partition
   */
  public Z gcd(final int shift) {
    Z g = Z.ZERO;
    for (final Z p : parts()) {
      g = g.gcd(p.add(shift));
      if (g.isOne()) {
        break;
      }
    }
    return g;
  }

  /**
   * Compute the gcd of either the odd parts or the halved even parts.
   * @param odd true for odd parts
   * @return greatest common divisor, zero if no part has the given parity
   */
  public Z parityGcd(final boolean odd) {
    Z g = Z.ZERO;
    for (final Z p : parts()) {
      if (p.isOdd() == odd) {
        g = g.gcd(odd ? p : p.divide2());
        if (g.isOne()) {
          break;
        }
      }
    }
    return g;
  }

  /**
   * Compute the gcd of the multiplicities.
   * @return greatest common divisor, zero for an empty partition
   */
  public long multiplicityGcd() {
    long g = 0;
    for (final int e : mMultiplicities) {
      g = Functions.GCD.l(g, e);
      if (g == 1) {
        break;
      }
    }
    return g;
  }

  /**
   * Test whether all part sizes have the same multiplicity.
   * @return true if all multiplicities are equal
   */
  public boolean uniform() {
    for (int j = 1; j < mMultiplicities.length; ++j) {
      if (mMultiplicities[j] != mMultiplicities[0]) {
        return false;
      }
    }
    return true;
  }

  /**
   * Test whether the parts admit a permutation with no adjacent equal parts.
   * @return true if the partition is separable
   */
  public boolean separable() {
    for (final int e : mMultiplicities) {
      if (e > mLength - e + 1) {
        return false;
      }
    }
    return true;
  }

  private static boolean related(final Z lo, final Z hi, final Relation relation) {
    switch (relation) {
      case COPRIME:
        return lo.gcd(hi).isOne();
      case NONCOPRIME:
        return !lo.gcd(hi).isOne();
      case INDIVISIBLE:
        return !hi.mod(lo).isZero();
      default:
        return hi.mod(lo).isZero();
    }
  }

  /**
   * Test a relation on pairs of parts.
   * @param relation relation to test
   * @param distinct suppress repeated copies of a part
   * @param consecutive only test adjacent pairs in ascending order
   * @return true if every specified pair satisfies the relation
   */
  public boolean pairs(final Relation relation, final boolean distinct, final boolean consecutive) {
    final Z[] p = parts();
    for (int j = 0; j < p.length; ++j) {
      if (!distinct && mMultiplicities[j] > 1 && !related(p[j], p[j], relation)) {
        return false;
      }
      for (int k = consecutive ? Math.max(0, j - 1) : 0; k < j; ++k) {
        if (!related(p[k], p[j], relation)) {
          return false;
        }
      }
    }
    return true;
  }
}
