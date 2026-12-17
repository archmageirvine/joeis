package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.Sequence0;

/**
 * Diagonal coefficients of finite products of powers of linear factors.
 * @author Gregory Morse
 */
public class LinearProductDiagonal extends Sequence0 {

  private final IntFunction<Z> mFactor;
  private final IntUnaryOperator mNumerator;
  private final IntUnaryOperator mDenominator;
  private final ArrayList<Z> mSums = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param factor coefficient c(k) for k from 1 to n
   * @param numerator exponent of each numerator factor 1+c(k)x
   * @param denominator exponent of each denominator factor 1-c(k)x
   */
  protected LinearProductDiagonal(final IntFunction<Z> factor, final IntUnaryOperator numerator, final IntUnaryOperator denominator) {
    mFactor = factor;
    mNumerator = numerator;
    mDenominator = denominator;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Update existing power sums; only the highest power is new.
    final Z c = mFactor.apply(mN);
    Z power = Z.ONE;
    for (int j = 0; j < mSums.size(); ++j) {
      power = power.multiply(c);
      mSums.set(j, mSums.get(j).add(power));
    }
    Z sum = power.multiply(c);
    for (int k = 1; k < mN; ++k) {
      sum = sum.add(mFactor.apply(k).pow(mN));
    }
    mSums.add(sum);
    final long p = mNumerator.applyAsInt(mN);
    final long q = mDenominator.applyAsInt(mN);
    return new LogDerivativeTransform(new LambdaSequence(0, j -> mSums.get(j.intValue()).multiply((j & 1) == 0 ? q + p : q - p))).a(mN);
  }
}
