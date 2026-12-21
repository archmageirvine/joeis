package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Coefficients of P(n) = (a(n) + b*x)*P(n-1) + (c(n) + d(n)*x)*P(n-2).
 * @author Gregory Morse
 */
public class LinearContinuantRows extends AbstractSequence {

  private final IntUnaryOperator mConstant;
  private final int mLinear;
  private final IntFunction<Z> mBackConstant;
  private final IntFunction<Z> mBackLinear;
  private int mN;
  private int mK = 0;
  private Z[] mRow = {Z.ONE};
  private Z[] mPrevious = {Z.ONE};

  /**
   * Construct the sequence with the starting row and its predecessor both 1.
   * @param offset sequence offset
   * @param firstRow index of the first polynomial row
   * @param constant a(n)
   * @param linear b
   * @param backConstant c(n)
   * @param backLinear d(n)
   */
  protected LinearContinuantRows(final int offset, final int firstRow, final IntUnaryOperator constant, final int linear,
                                 final IntFunction<Z> backConstant, final IntFunction<Z> backLinear) {
    super(offset);
    mN = firstRow;
    mConstant = constant;
    mLinear = linear;
    mBackConstant = backConstant;
    mBackLinear = backLinear;
  }

  private static void accumulate(final Z[] target, final Z[] source, final Z constant, final Z linear) {
    for (int k = 0; k < source.length; ++k) {
      target[k] = target[k].add(source[k].multiply(constant));
      target[k + 1] = target[k + 1].add(source[k].multiply(linear));
    }
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      final Z[] row = new Z[Math.max(mRow.length, mPrevious.length) + 1];
      Arrays.fill(row, Z.ZERO);
      ++mN;
      accumulate(row, mRow, Z.valueOf(mConstant.applyAsInt(mN)), Z.valueOf(mLinear));
      accumulate(row, mPrevious, mBackConstant.apply(mN), mBackLinear.apply(mN));
      int length = row.length;
      while (length > 1 && row[length - 1].isZero()) {
        --length;
      }
      mPrevious = mRow;
      mRow = Arrays.copyOf(row, length);
      mK = 0;
    }
    return mRow[mK++];
  }
}
