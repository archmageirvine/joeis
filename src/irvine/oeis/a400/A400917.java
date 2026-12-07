package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.a007.A007521;

/**
 * A400917 a(n) = f(p) = Sum_{r} (-1)^floor(r^2/p), where p = A007521(n) and r runs over the quartic residues mod p in the range 1..p-1.
 * @author Sean A. Irvine
 */
public class A400917 extends A007521 {

  @Override
  public Z next() {
    final Z p = super.next();
    final Z p1 = p.subtract(1);
    final Z e = p1.divide(4);
    Z sum = Z.ZERO;
    final Z end = p.add(1).divide2();
    for (Z m = Z.ONE; m.compareTo(end) < 0; m = m.add(1)) {
      final Z r = m.modPow(e, p);
      if (r.isOne()) {
        sum = sum.add(Z.NEG_ONE.pow(m.square().divide(p)));
      } else if (r.equals(p1)) {
        sum = sum.subtract(Z.NEG_ONE.pow(m.square().divide(p)));
      }
    }
    return sum;
  }
}
