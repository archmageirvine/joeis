package irvine.oeis.a117;

import irvine.math.z.Z;
import irvine.oeis.transform.ShiftMoebiusTransform;
import irvine.oeis.triangle.Triangle;

/**
 * A117165 Triangle of coefficients for the Shift-Moebius transform, read by rows.
 * @author Gregory Morse
 */
public class A117165 extends Triangle {

  private final boolean mInverse;
  private int mIndex = -1;
  private Z[] mCoefficients;

  /** Construct the sequence. */
  public A117165() {
    this(false);
  }

  /**
   * Choose the forward or inverse transform coefficients.
   * @param inverse true for the inverse
   */
  protected A117165(final boolean inverse) {
    super(1);
    mInverse = inverse;
  }

  @Override
  protected Z compute(final int n, final int k) {
    if (n != mIndex) {
      mCoefficients = ShiftMoebiusTransform.row(n + 1, mInverse);
      mIndex = n;
    }
    return mCoefficients[k + 1];
  }
}
