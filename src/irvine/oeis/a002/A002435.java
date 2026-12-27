package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000364;

/**
 * A002435 Second-order Euler numbers.
 * @author Sean A. Irvine
 */
public class A002435 extends Sequence1 {

  private final A000364 mEuler = new A000364();
  private Z mA = mEuler.next();
  private Z mB = mEuler.next();
  private boolean mEven = false;

  @Override
  public Z next() {
    // The constant term of the derivative quotient needs just two successive secant numbers.
    mEven = !mEven;
    if (mEven) {
      mA = mB;
      mB = mEuler.next();
      return mB.subtract(mA.multiply(5)).abs().divide(6);
    }
    return mB.subtract(mA).abs().divide2();
  }
}
