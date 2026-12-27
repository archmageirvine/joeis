package irvine.oeis.base;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence1;

/**
 * Counts and aggregates over coprimes that do not divide n-1.
 * @author Gregory Morse
 */
public class StrongCoprimeStatistics extends LambdaSequence {

  /** Statistic of the strong coprimes. */
  protected enum Mode {
    COUNT, SUM, PRODUCT, COMPLEMENT, LEAST, GREATEST
  }

  /**
   * Choose the statistic, candidate type, and stride of the argument.
   * @param mode statistic
   * @param primes restrict to primes
   * @param stride argument multiplier
   */
  protected StrongCoprimeStatistics(final Mode mode, final boolean primes, final int stride) {
    super(0, n -> aggregate(Math.multiplyExact(n, stride), mode, primes));
  }

  /**
   * Test the arithmetic relation, without bounding k by n.
   * @param n argument
   * @param k candidate positive integer
   * @return whether k is coprime to n and does not divide n-1
   */
  public static boolean isStrongCoprime(final long n, final long k) {
    return k > 0 && n > 1 && (n - 1) % k != 0 && Functions.GCD.l(n, k) == 1;
  }

  private static boolean accepts(final long n, final long k, final boolean primes) {
    return isStrongCoprime(n, k) && (!primes || Z.valueOf(k).isProbablePrime());
  }

  private static Z aggregate(final long n, final Mode mode, final boolean primes) {
    if (n == 1 && (mode == Mode.LEAST || mode == Mode.GREATEST)) {
      return Z.ONE;
    }
    if (n == 1 && mode == Mode.COMPLEMENT) {
      return Z.ZERO;
    }
    Z result = mode == Mode.PRODUCT ? Z.ONE : mode == Mode.COMPLEMENT ? Z.valueOf(n) : Z.ZERO;
    for (long k = 1; k < n; ++k) {
      if (accepts(n, k, primes)) {
        switch (mode) {
          case PRODUCT:
            result = result.multiply(k);
            break;
          case SUM:
            result = result.add(k);
            break;
          case COMPLEMENT:
            result = result.subtract(1);
            break;
          case LEAST:
            return Z.valueOf(k);
          case GREATEST:
            result = Z.valueOf(k);
            break;
          default:
            result = result.add(1);
            break;
        }
      }
    }
    return result;
  }

  /**
   * Count integers up to n that are coprime to n and are not nontrivial divisors of k.
   * @param n upper bound and coprimality modulus
   * @param k divisor modulus
   * @return restricted totient
   */
  public static long restrictedTotient(final long n, final long k) {
    long count = 1;
    for (long j = 2; j < n; ++j) {
      if (k % j != 0 && Functions.GCD.l(n, j) == 1) {
        ++count;
      }
    }
    return count;
  }

  /** Increasing rows of strong coprimes, with a zero for empty rows. */
  public abstract static class Rows extends Sequence1 {

    private final boolean mPrimes;
    private long mN = 0;
    private long mCandidate = 1;
    private boolean mHasTerm = false;

    /**
     * Choose whether to list all strong coprimes or only primes.
     * @param primes restrict the candidates to primes
     */
    protected Rows(final boolean primes) {
      mPrimes = primes;
    }

    @Override
    public Z next() {
      while (true) {
        while (mCandidate < mN) {
          final long k = mCandidate++;
          if (accepts(mN, k, mPrimes)) {
            mHasTerm = true;
            return Z.valueOf(k);
          }
        }
        if (mN > 0 && !mHasTerm) {
          mHasTerm = true;
          return mN == 1 && !mPrimes ? Z.ONE : Z.ZERO;
        }
        ++mN;
        mCandidate = 1;
        mHasTerm = false;
      }
    }
  }
}
