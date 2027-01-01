package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a398.A398810;

/**
 * A403968 a(n) = n^5 - A398810(n): number of lattice points in the 5-dimensional hypercube [1,n]^5 not covered by any box [1,x_1] X [1,x_2] X [1,x_3] X [1,x_4] X [1,x_5] with x_1*x_2*x_3*x_4*x_5 = n.
 * @author Sean A. Irvine
 */
public class A403968 extends A398810 {

  @Override
  public Z next() {
    final Z t = super.next();
    return Z.valueOf(mN).pow(5).subtract(t);
  }
}
