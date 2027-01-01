package irvine.oeis.a160;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160474 The Zeta triangle.
 * @author Gregory Morse
 */
public class A160474 extends Triangle {

  private final A160475 mFirst;
  private final A160479 mZL = new A160479();
  private final boolean mLambda;
  private Z mScale = Z.ONE;

  /**
   * Construct the sequence.
   * @param lambda use the Lambda triangle
   */
  protected A160474(final boolean lambda) {
    setOffset(2);
    hasRAM(false);
    mLambda = lambda;
    mFirst = lambda ? new A160488() : new A160475();
  }

  /** Construct the sequence. */
  public A160474() {
    this(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (k == 0) {
      if (n > 0) {
        mScale = mZL.next();
      }
      return mFirst.next();
    }
    final long b = mLambda ? 2L * n + 1 : n + 1L;
    return get(n - 1, k - 1).subtract(get(n - 1, k).multiply(b * b)).multiply(mScale);
  }
}
