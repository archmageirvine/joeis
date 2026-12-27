package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A087951 Partial quotients of the continued fraction of sqrt(2), having 8 as the constant numerator: sqrt(2) = a(0) + 8/(a(1) + 8/(a(2) + 8/(a(3) +...))).
 * @author Sean A. Irvine
 */
public class A087951 extends Sequence0 {

  private A087950.Surd mX = null;

  @Override
  public Z next() {
    mX = mX == null ? new A087950.Surd(Z.ZERO, Z.ONE, Z.ONE) : A087950.next(mX, Z.EIGHT);
    return A087950.floor(mX);
  }
}
