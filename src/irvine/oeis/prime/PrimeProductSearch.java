package irvine.oeis.prime;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Prime searches around products involving consecutive primes or their indices.
 * @author Gregory Morse
 */
public class PrimeProductSearch extends Sequence1 {

  /** Search condition. */
  protected enum Mode {
    /** Distance to the previous prime below the product. */
    PREVIOUS_PRODUCT,
    /** Distance from n times prime(n) to the closest prime at or below it. */
    AT_MOST_MULTIPLE,
    /** Least positive gap multiplier giving a prime above the product. */
    PRODUCT_PROGRESSION,
    /** Prime values of a product minus four. */
    PRIME_SUBTRACT_FOUR,
    /** Even semiprime values of a product minus one. */
    EVEN_SEMIPRIME,
    /** Semiprime values of a product minus one. */
    SEMIPRIME
  }

  private final Fast mPrime = new Fast();
  private final Mode mMode;
  private final Z[] mPrimes;
  private Z mProduct = Z.ONE;
  private long mN = 0;
  private int mHead = 0;

  /**
   * Construct the sequence.
   * @param mode search condition
   */
  protected PrimeProductSearch(final Mode mode) {
    this(mode, 2);
  }

  /**
   * Construct the sequence.
   * @param mode search condition
   * @param width number of consecutive primes
   */
  protected PrimeProductSearch(final Mode mode, final int width) {
    mMode = mode;
    mPrimes = new Z[width];
    Z p = Z.ONE;
    for (int k = 0; k < width; ++k) {
      p = mPrime.nextPrime(p);
      mPrimes[k] = p;
      mProduct = mProduct.multiply(p);
    }
  }

  private void advance() {
    final Z p = mPrime.nextPrime(mPrimes[(mHead + mPrimes.length - 1) % mPrimes.length]);
    mProduct = mProduct.divide(mPrimes[mHead]).multiply(p);
    mPrimes[mHead] = p;
    mHead = (mHead + 1) % mPrimes.length;
    ++mN;
  }

  @Override
  public Z next() {
    while (true) {
      final Z product = mProduct;
      final Z p = mPrimes[mHead];
      final Z q = mPrimes[(mHead + 1) % mPrimes.length];
      advance();
      switch (mMode) {
        case PREVIOUS_PRODUCT:
          return product.subtract(mPrime.prevPrime(product));
        case AT_MOST_MULTIPLE:
          final Z multiple = p.multiply(mN);
          return multiple.subtract(mPrime.prevPrime(multiple.add(1)));
        case PRODUCT_PROGRESSION:
          final Z step = q.subtract(p);
          Z v = product;
          Z k = Z.ZERO;
          do {
            v = v.add(step);
            k = k.add(1);
          } while (!mPrime.isPrime(v));
          return k;
        case PRIME_SUBTRACT_FOUR:
          final Z t = product.subtract(4);
          if (mPrime.isPrime(t)) {
            return t;
          }
          break;
        case EVEN_SEMIPRIME:
        case SEMIPRIME:
          final Z u = product.subtract(1);
          if (u.isEven() ? mPrime.isPrime(u.divide2()) : mMode == Mode.SEMIPRIME && Functions.BIG_OMEGA.i(u) == 2) {
            return u;
          }
          break;
        default:
          throw new IllegalStateException();
      }
    }
  }
}
