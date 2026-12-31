package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a398.A398810;

/**
 * A403968 allocated for Soslan Daurov.
 * @author Sean A. Irvine
 */
public class A403968 extends A398810 {

  @Override
  public Z next() {
    final Z t = super.next();
    return Z.valueOf(mN).pow(5).subtract(t);
  }
}
