package irvine.oeis.a079;

import irvine.math.z.Z;
import irvine.oeis.a051.A051576;

/**
 * A079683 Order of Burnside group B(6,n) of exponent 6 and rank n.
 * @author Georg Fischer
 */
public class A079683 extends A051576 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Hall's formula in terms of the orders of the free groups of exponent 3.
    final Z i = super.next().multiply(mN - 1).add(1);
    final Z j = Z.valueOf(mN - 1).shiftLeft(mN).add(1);
    return Z.THREE.pow(j.square().add(5).multiply(j).divide(6)).shiftLeft(i.longValueExact());
  }
}
