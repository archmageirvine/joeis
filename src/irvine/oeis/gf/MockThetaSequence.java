package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sums of shifted finite products and quotients of binomials.
 * Update the preceding product instead of rebuilding each summand.
 * @author Gregory Morse
 */
public abstract class MockThetaSequence extends Sequence0 {

  private Z[] mCoeffs = new Z[0];
  private int mN = -1;

  /** A truncated sum and its current product, initially 0 and 1 respectively. */
  protected static final class Expansion {
    private final Z[] mSum;
    private final Z[] mProduct;
    private int mShift;

    private Expansion(final int length) {
      mSum = new Z[length];
      mProduct = new Z[length];
      Arrays.fill(mSum, Z.ZERO);
      Arrays.fill(mProduct, Z.ZERO);
      mProduct[0] = Z.ONE;
    }

    /**
     * Set the nondecreasing leading exponent of the next summand.
     * @param shift exponent
     * @return whether the summand can contribute
     */
    public boolean shift(final long shift) {
      if (shift >= mSum.length) {
        return false;
      }
      mShift = (int) shift;
      return true;
    }

    /**
     * Multiply the product by 1 plus or minus a power of x.
     * @param degree exponent
     * @param plus true for addition
     */
    public void multiply(final int degree, final boolean plus) {
      for (int j = mSum.length - mShift - 1; j >= degree; --j) {
        mProduct[j] = plus ? mProduct[j].add(mProduct[j - degree]) : mProduct[j].subtract(mProduct[j - degree]);
      }
    }

    /**
     * Divide the product by 1 plus or minus a power of x.
     * @param degree exponent
     * @param plus true for addition in the denominator
     */
    public void divide(final int degree, final boolean plus) {
      for (int j = degree; j < mSum.length - mShift; ++j) {
        mProduct[j] = plus ? mProduct[j].subtract(mProduct[j - degree]) : mProduct[j].add(mProduct[j - degree]);
      }
    }

    /**
     * Accumulate the shifted product with the indicated sign.
     * @param positive true to add
     */
    public void add(final boolean positive) {
      add(positive, 0);
    }

    /**
     * Accumulate another copy of the product with an extra shift.
     * @param positive true to add
     * @param extra additional exponent
     */
    public void add(final boolean positive, final int extra) {
      for (int j = mShift + extra; j < mSum.length; ++j) {
        mSum[j] = positive ? mSum[j].add(mProduct[j - mShift - extra]) : mSum[j].subtract(mProduct[j - mShift - extra]);
      }
    }

    /**
     * Add the current product.
     */
    public void add() {
      add(true);
    }

    /**
     * Adjust the constant term of the sum.
     * @param delta adjustment
     */
    public void addConstant(final int delta) {
      mSum[0] = mSum[0].add(delta);
    }
  }

  /**
   * Accumulate the defining series up to the requested precision.
   * @param series current expansion
   */
  protected abstract void expand(Expansion series);

  @Override
  public Z next() {
    if (++mN == mCoeffs.length) {
      final Expansion series = new Expansion(Math.max(8, Math.multiplyExact(mN, 2)));
      expand(series);
      mCoeffs = series.mSum;
    }
    return mCoeffs[mN];
  }
}
