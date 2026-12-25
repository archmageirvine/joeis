package irvine.oeis.gf;

import java.util.function.LongFunction;
import java.util.function.LongUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Factorial-scaled coefficients of a weighted sum of x^d(k)*exp(r(k)*x^s(k)).
 * @author Gregory Morse
 */
public class ExponentialMomentSum extends AbstractSequence {
  private final long mStart;
  private final LongUnaryOperator mDegree;
  private final LongFunction<Z> mRate;
  private final LongUnaryOperator mDilation;
  private final LongFunction<Z> mWeight;
  private final boolean mFactorial;
  private final boolean mEven;
  private long mN;

  /**
   * Construct the series.
   * @param offset sequence offset
   * @param start first summation index
   * @param degree strictly increasing leading-degree function
   * @param rate multiplier of the monomial in the exponential
   * @param dilation degree of that monomial, always positive
   * @param weight multiplier of the summand
   * @param factorial divide each summand by k!
   * @param even retain only even powers in each exponential
   */
  protected ExponentialMomentSum(final int offset, final long start, final LongUnaryOperator degree, final LongFunction<Z> rate,
                                 final LongUnaryOperator dilation, final LongFunction<Z> weight, final boolean factorial, final boolean even) {
    super(offset);
    mN = offset - 1L;
    mStart = start;
    mDegree = degree;
    mRate = rate;
    mDilation = dilation;
    mWeight = weight;
    mFactorial = factorial;
    mEven = even;
  }

  @Override
  public Z next() {
    final Z scale = Functions.FACTORIAL.z(++mN);
    Z total = Z.ZERO;
    for (long k = mStart; ; ++k) {
      final long e = mN - mDegree.applyAsLong(k);
      if (e < 0) {
        break;
      }
      final long s = mDilation.applyAsLong(k);
      if (e % s == 0 && (!mEven || ((e / s) & 1) == 0)) {
        final long j = e / s;
        Z denom = Functions.FACTORIAL.z(j);
        if (mFactorial) {
          denom = denom.multiply(Functions.FACTORIAL.z(k));
        }
        total = total.add(scale.divide(denom).multiply(mWeight.apply(k)).multiply(mRate.apply(k).pow(j)));
      }
    }
    return total;
  }
}
