package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.a398.A398809;

/**
 * A403967 a(n) = n^4 - A398809(n): number of lattice points in the 4-dimensional hypercube [1,n]^4 not covered by any box [1,x_1] X [1,x_2] X [1,x_3] X [1,x_4] with x_1*x_2*x_3*x_4 = n.
 * @author Sean A. Irvine
 */
public class A403967 extends A398809 {

  @Override
  public Z next() {
    final Z t = super.next();
    return Z.valueOf(mN).pow(4).subtract(t);
  }
}
