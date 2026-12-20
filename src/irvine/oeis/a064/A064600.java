package irvine.oeis.a064;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A064600 a(n) indicates the position of 5 after n iterations of A064553.
 * @author Sean A. Irvine
 */
public class A064600 extends Sequence0 {

  // A prime p has the unique preimage prime(p - 1) under A064553.
  private Z mPosition = null;

  @Override
  public Z next() {
    mPosition = mPosition == null ? Z.FIVE : Functions.PRIME.z(mPosition.subtract(1));
    return mPosition;
  }
}
