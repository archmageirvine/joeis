package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a398.A398809;

/**
 * A403967 allocated for Soslan Daurov.
 * @author Sean A. Irvine
 */
public class A403967 extends A398809 {

  @Override
  public Z next() {
    final Z t = super.next();
    return Z.valueOf(mN).pow(4).subtract(t);
  }
}
