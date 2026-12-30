package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.a359.A359614;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A364228 Triangle read by rows: T(n, k) is the number of n X n Hermitian Toeplitz matrices of rank k using all the integers 1, 2, ..., n and with all off-diagonal elements purely imaginary.
 * @author Gregory Morse
 */
public class A364228 extends BaseTriangle {

  private final boolean mUseCache;
  private Z[] mRow = new Z[0];

  /** Construct the sequence. */
  public A364228() {
    this(true);
  }

  /**
   * Construct the sequence.
   * @param useCache use precomputed results for slow orders
   */
  public A364228(final boolean useCache) {
    super(1, 1, 1);
    mUseCache = useCache;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (mRow.length != n + 1) {
      mRow = A359614.ranks(n, mUseCache);
    }
    return mRow[k];
  }
}
