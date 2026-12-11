package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntFunction;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.FactoredNeighborPrimality;
import irvine.math.z.Z;

/**
 * Search for the first prime of the form k times a factored step, plus or minus one.
 * @author Gregory Morse
 */
public class CertifiedProgressionPrime extends AbstractSequence {

  /** Allowed residues relative to a multiple of the step. */
  public enum Side {
    /** One above a multiple. */
    PLUS,
    /** One below a multiple. */
    MINUS,
    /** Either side. */
    EITHER
  }

  private final IntFunction<FactoredNeighborPrimality> mStep;
  private final Side mSide;
  private final int mStart;
  private final int mStride;
  private final boolean mReturnPrime;
  private int mN;

  /**
   * Define a sequence of searches.
   * @param offset sequence offset
   * @param step function returning the factored step
   * @param side allowed residues
   * @param start first multiplier to try
   * @param stride increment in the multiplier
   * @param returnPrime true to return the prime instead of its multiplier
   */
  protected CertifiedProgressionPrime(final int offset, final IntFunction<FactoredNeighborPrimality> step,
                                      final Side side, final int start, final int stride, final boolean returnPrime) {
    super(offset);
    mN = offset - 1;
    mStep = step;
    mSide = side;
    mStart = start;
    mStride = stride;
    mReturnPrime = returnPrime;
  }

  private static FactoredNeighborPrimality factored(final Z step, final long samePrimeDivisors) {
    final int[] primes = Arrays.stream(Jaguar.factor(samePrimeDivisors).toZArray()).mapToInt(Z::intValueExact).toArray();
    return new FactoredNeighborPrimality(step, primes);
  }

  /**
   * Use a fixed factor times a fixed base to the power n.
   * @param factor constant positive factor
   * @param base constant positive base
   * @return factored-step function
   */
  protected static IntFunction<FactoredNeighborPrimality> fixedPower(final int factor, final int base) {
    return n -> factored(Z.valueOf(base).pow(n).multiply(factor), n == 0 ? factor : (long) factor * base);
  }

  /**
   * Use n raised to a fixed positive power.
   * @param exponent positive power
   * @return factored-step function
   */
  protected static IntFunction<FactoredNeighborPrimality> variablePower(final int exponent) {
    return n -> factored(Z.valueOf(n).pow(exponent), n);
  }

  /**
   * Use n raised to the power n.
   * @param n index
   * @return factored step
   */
  protected static FactoredNeighborPrimality selfPower(final int n) {
    return factored(Z.valueOf(n).pow(n), Math.max(1, n));
  }

  /**
   * Use n times 2 to the power n.
   * @param n positive index
   * @return factored step
   */
  protected static FactoredNeighborPrimality scaledBinaryPower(final int n) {
    return factored(Z.valueOf(n).shiftLeft(n), 2L * n);
  }

  @Override
  public Z next() {
    final FactoredNeighborPrimality test = mStep.apply(++mN);
    final Z step = test.divisor();
    final Z interval = step.multiply(mStride);
    Z multiple = step.multiply(mStart);
    for (Z k = Z.valueOf(mStart); ; k = k.add(mStride), multiple = multiple.add(interval)) {
      if (mSide != Side.PLUS) {
        final Z below = multiple.subtract(1);
        if (test.isPrime(below, false)) {
          return mReturnPrime ? below : k;
        }
      }
      if (mSide != Side.MINUS) {
        final Z above = multiple.add(1);
        if (test.isPrime(above, true)) {
          return mReturnPrime ? above : k;
        }
      }
    }
  }
}
