package irvine.oeis.triangle;

import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Centered Gaussian binomials expressed in the trace variable q + 1/q.
 * @author Gregory Morse
 */
public class GaussianTraceTriangle extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private final Polynomial<Z>[] mCoefficients;
  private final int mInitialPairs;
  private Polynomial<Z> mTrace = RING.monomial(Z.ONE, 1);
  private Polynomial<Z> mPreviousTrace = Polynomial.create(2);
  private int mPairs = 0;
  private int mN = -1;
  private int mIndex = 0;
  private Polynomial<Z> mRow = RING.zero();

  /**
   * Construct the triangle for Gaussian binomials with top index 2*n + intercept.
   * @param intercept odd top-index intercept
   * @param choose lower index of the Gaussian binomial
   */
  @SuppressWarnings("unchecked")
  protected GaussianTraceTriangle(final int intercept, final int choose) {
    mInitialPairs = (intercept - 1) / 2;
    mCoefficients = (Polynomial<Z>[]) new Polynomial<?>[choose + 1];
    Arrays.fill(mCoefficients, RING.zero());
    mCoefficients[0] = RING.one();
    mCoefficients[1] = RING.one();
  }

  private void advance() {
    for (int k = mCoefficients.length - 1; k >= 1; --k) {
      mCoefficients[k] = RING.add(mCoefficients[k], RING.multiply(mTrace, mCoefficients[k - 1]));
      if (k > 1) {
        mCoefficients[k] = RING.add(mCoefficients[k], mCoefficients[k - 2]);
      }
    }
    final Polynomial<Z> trace = RING.subtract(mTrace.shift(1), mPreviousTrace);
    mPreviousTrace = mTrace;
    mTrace = trace;
    ++mPairs;
  }

  @Override
  public Z next() {
    if (mN < 0 || mIndex > mRow.degree()) {
      ++mN;
      while (mPairs < mInitialPairs + mN) {
        advance();
      }
      mRow = mCoefficients[mCoefficients.length - 1];
      mIndex = 0;
    }
    return mRow.coeff(mIndex++);
  }
}
