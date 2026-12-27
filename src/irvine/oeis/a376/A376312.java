package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.a078.A078147;

/**
 * A376312 Run-compression of first differences (A078147) of nonsquarefree numbers (A013929).
 * @author Gregory Morse
 */
public class A376312 extends A078147 {

  private Z mPrevious = Z.ZERO;

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.equals(mPrevious));
    mPrevious = t;
    return t;
  }
}
