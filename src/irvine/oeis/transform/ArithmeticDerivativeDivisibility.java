package irvine.oeis.transform;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.util.ArithmeticDerivativeBlock;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;
import irvine.util.array.LongDynamicLongArray;

/**
 * Least additive or multiplicative step giving a multiple of the arithmetic derivative.
 * @author Gregory Morse
 */
public class ArithmeticDerivativeDivisibility extends Sequence2 {
  private static final int BLOCK_SIZE = 4096;
  private final ArithmeticDerivativeBlock mBlock = new ArithmeticDerivativeBlock(BLOCK_SIZE);
  private final LongDynamicLongArray mDerivatives = new LongDynamicLongArray();
  private final Map<Z, Long> mMultipliers = new HashMap<>();
  private final boolean mMultiply;
  private final boolean mQuotient;
  private long mEnd = 1;
  private long mN = 1;

  /**
   * Choose the search operation and result.
   * @param multiply use multiplication instead of addition
   * @param quotient return the derivative quotient instead of the step
   */
  protected ArithmeticDerivativeDivisibility(final boolean multiply, final boolean quotient) {
    mMultiply = multiply;
    mQuotient = quotient;
  }

  private long derivative(final long n) {
    while (n >= mEnd) {
      mBlock.sieve(mEnd);
      for (int k = 0; k < BLOCK_SIZE; ++k) {
        mDerivatives.set(mEnd + k, mBlock.longValue(k));
      }
      mEnd += BLOCK_SIZE;
    }
    return mDerivatives.get(n);
  }

  private Z exactDerivative(final long n) {
    final long d = derivative(n);
    return d >= 0 ? Z.valueOf(d) : Functions.ARD.z(n);
  }

  private long firstMultiple(final long start, final Z modulus) {
    if (modulus.bitLength() <= Long.SIZE - 1) {
      final long m = modulus.longValueExact();
      long k = start;
      while (true) {
        final long d = derivative(k);
        if (d >= 0 ? d % m == 0 : exactDerivative(k).mod(modulus).isZero()) {
          return k;
        }
        ++k;
      }
    }
    long k = start;
    while (!exactDerivative(k).mod(modulus).isZero()) {
      ++k;
    }
    return k;
  }

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    final Z derivative = exactDerivative(mN);
    if (mMultiply) {
      // D(n*m) = m*D(n) + n*D(m).
      final Z gcd = n.gcd(derivative);
      final Z modulus = derivative.divide(gcd);
      final long m = mMultipliers.computeIfAbsent(modulus, d -> firstMultiple(2, d));
      return mQuotient ? exactDerivative(m).divide(modulus).multiply(n.divide(gcd)).add(m) : Z.valueOf(m);
    }
    final long k = firstMultiple(mN + 1, derivative);
    return mQuotient ? exactDerivative(k).divide(derivative) : Z.valueOf(k - mN);
  }
}
