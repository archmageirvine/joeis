package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a028.A028594;

/**
 * A002653 Expansion of (theta_3(z)*theta_3(7z)+theta_2(z)*theta_2(7z))^3.
 * @author Sean A. Irvine
 */
public class A002653 extends Sequence0 {

  private final A028594 mTheta = new A028594() {
    @Override
    protected int power() {
      return 3;
    }
  };

  @Override
  public Z next() {
    return mTheta.next();
  }
}
