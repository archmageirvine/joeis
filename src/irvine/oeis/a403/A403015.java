package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a059.A059441;

/**
 * A403015 allocated for Oleg Evnin.
 * @author Sean A. Irvine
 */
public class A403015 extends A059441 {

  private int mN = -1;

  @Override
  public Z next() {
    return regularRow(++mN).coeff(10);
  }
}
