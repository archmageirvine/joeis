package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052751 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052751 extends EulerTransform {

  private final int mPower;

  /**
   * Construct the sequence.
   * @param power exponent inside the Euler transform
   */
  protected A052751(final int power) {
    super(0, 1);
    mPower = power;
  }

  /** Construct the sequence. */
  public A052751() {
    this(3);
  }

  @Override
  protected Z advance() {
    // The input is x*A(x)^power. Reuse the logarithmic derivative of A.
    if (mN == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 1; k < mN; ++k) {
      sum = sum.add(mCs.get(k).multiply(mAs.get(mN - k)));
    }
    return sum.multiply(mPower).divide(mN - 1);
  }
}
