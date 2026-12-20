package irvine.oeis.a052;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A052872 A simple grammar.
 * @author Sean A. Irvine
 */
public class A052872 extends EulerTransform {

  /** Construct the sequence. */
  public A052872() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // A is the Euler transform of D = x*A*(1+D).
    if (mN == 1) {
      return Z.ONE;
    }
    Z sum = mBs.get(mN - 1).add(mAs.get(mN - 1));
    for (int k = 1; k < mN - 1; ++k) {
      sum = sum.add(mBs.get(k).multiply(mAs.get(mN - 1 - k)));
    }
    return sum;
  }
}
