package irvine.oeis;

import java.util.function.LongBinaryOperator;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Sum a statistic of the minimum norm Bezout coefficients over a growing square.
 * @author Gregory Morse
 */
public class BezoutCoefficientSum extends Sequence1 {

  private final boolean mCoprime;
  private final LongBinaryOperator mFunction;
  private int mN = 0;
  private Z mSum = Z.ZERO;

  /**
   * Construct the sequence.
   * @param coprime restrict to coprime pairs
   * @param function statistic of the two coefficients
   */
  public BezoutCoefficientSum(final boolean coprime, final LongBinaryOperator function) {
    mCoprime = coprime;
    mFunction = function;
  }

  @Override
  public Z next() {
    ++mN;
    if (!mCoprime || mN == 1) {
      // On the diagonal the two minima tie; choose (0, 1).
      mSum = mSum.add(mFunction.applyAsLong(0, 1));
    }
    for (int k = 1; k < mN; ++k) {
      final long g = Functions.GCD.l(k, mN);
      if (!mCoprime || g == 1) {
        final long x = k / g;
        final long y = mN / g;
        // Center the inverse to minimize both absolute coefficients.
        final long r = LongUtils.modInverse(x, y);
        final long u = 2 * r > y ? r - y : r;
        final long v = (1 - u * x) / y;
        mSum = mSum.add(mFunction.applyAsLong(u, v)).add(mFunction.applyAsLong(v, u));
      }
    }
    return mSum;
  }
}
