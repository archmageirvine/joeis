package irvine.factor.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Advance the primes in a factorization without changing their exponents.
 * @author Gregory Morse
 */
public final class PrimeShiftFactors {

  private static final class AlternatingPrimes {

    private final Fast mPrime = new Fast();
    private final List<Z> mPrimes = new ArrayList<>();
    private final Map<Z, Integer> mRank = new HashMap<>();
    private Z mThree = Z.ONE;
    private Z mOne = Z.ONE;

    private void extend() {
      final int k = mPrimes.size();
      final Z p;
      if (k == 0) {
        p = Z.TWO;
      } else if ((k & 1) == 1) {
        mThree = next(mPrime, mThree, 3);
        p = mThree;
      } else {
        mOne = next(mPrime, mOne, 1);
        p = mOne;
      }
      mRank.put(p, k);
      mPrimes.add(p);
    }

    Z shift(final Z p, final int steps) {
      return at(Math.addExact(rank(p), steps));
    }

    int rank(final Z p) {
      while (!mRank.containsKey(p)) {
        extend();
      }
      return mRank.get(p);
    }

    Z at(final int k) {
      if (k < 0) {
        return Z.ONE;
      }
      while (mPrimes.size() <= k) {
        extend();
      }
      return mPrimes.get(k);
    }
  }

  private final AlternatingPrimes mOrder;
  private final Fast mResiduePrime;
  private final Fast mNaturalPrime = new Fast();

  /**
   * Choose the order of the primes.
   * @param alternate whether to put 2 first, then alternate primes congruent to 3 and 1 modulo 4
   */
  public PrimeShiftFactors(final boolean alternate) {
    this(alternate, false);
  }

  private PrimeShiftFactors(final boolean alternate, final boolean sameResidue) {
    mOrder = alternate ? new AlternatingPrimes() : null;
    mResiduePrime = sameResidue ? new Fast() : null;
  }

  /**
   * Choose the order preserving each odd prime's residue modulo 4.
   * @return the corresponding forward shifter
   */
  public static PrimeShiftFactors sameResidue() {
    return new PrimeShiftFactors(false, true);
  }

  private static Z next(final Fast prime, final Z p, final long residue) {
    Z q = p;
    do {
      q = prime.nextPrime(q);
    } while (q.mod(4) != residue);
    return q;
  }

  private Z shiftPrime(final Z p, final int steps) {
    if (mResiduePrime != null) {
      if (steps < 0) {
        throw new IllegalArgumentException("Only forward shifts use the residue-preserving rule.");
      }
      Z q = p;
      for (int k = 0; k < steps; ++k) {
        q = Z.TWO.equals(q) ? Z.THREE : next(mResiduePrime, q, q.mod(4));
      }
      return q;
    }
    if (mOrder != null) {
      return mOrder.shift(p, steps);
    }
    if (steps == 1 || (steps > 0 && p.bitLength() > 20)) {
      Z q = p;
      for (int k = 0; k < steps; ++k) {
        q = mNaturalPrime.nextPrime(q);
      }
      return q;
    }
    final Z i = Functions.PRIME_PI.z(p).add(steps);
    return i.signum() <= 0 ? Z.ONE : Functions.PRIME.z(i);
  }

  /**
   * Advance all prime factors.
   * @param factors source factors
   * @param steps number of steps to advance (the natural and alternating orders also permit retreat)
   * @return shifted factors
   */
  public FactorSequence shift(final FactorSequence factors, final int steps) {
    if (steps == 0) {
      return factors;
    }
    return translate(factors, p -> shiftPrime(p, steps));
  }

  /**
   * Transfer prime indices between the ordinary and alternating orders.
   * @param factors source factors
   * @param inverse convert from alternating to ordinary indices if true
   * @return the factorization after converting its prime labels
   */
  public FactorSequence reorder(final FactorSequence factors, final boolean inverse) {
    if (mOrder == null) {
      throw new IllegalStateException("The alternating prime order is required.");
    }
    return translate(factors, p -> inverse ? Functions.PRIME.z(1L + mOrder.rank(p))
                                          : mOrder.at(Functions.PRIME_PI.z(p).intValueExact() - 1));
  }

  private static FactorSequence translate(final FactorSequence factors, final UnaryOperator<Z> substitution) {
    final FactorSequence shifted = new FactorSequence();
    for (final Z p : factors.toZArray()) {
      if (p.compareTo(Z.ONE) > 0) {
        final Z q = substitution.apply(p);
        if (!q.isOne()) {
          shifted.add(q, FactorSequence.PRIME, factors.getExponent(p));
        }
      }
    }
    return shifted;
  }
}
