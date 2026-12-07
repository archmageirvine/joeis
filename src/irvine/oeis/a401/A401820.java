package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a007.A007521;

/**
 * A401820 a(n) = e(p) = Sum_{r} (-1)^floor(r^2/p), where p = A007521(n) and r runs over the numbers in the range 1..p-1 that are congruent mod p to twice a quartic residue.
 * @author Sean A. Irvine
 */
public class A401820 extends A007521 {

  @Override
  public Z next() {
    final Z p = super.next();
    final Z p1 = p.subtract(1);
    final Z d = p1.divide(4);
    final Z ip = Z.TWO.modPow(d, p);
    final Z ip3 = ip.modPow(3, p);
    Z sum = Z.ZERO;
    final Z end = p.add(1).divide2();
    for (Z m = Z.ONE; m.compareTo(end) < 0; m = m.add(1)) {
      final Z r = m.modPow(d, p);
      if (r.equals(ip)) {
        sum = sum.add(Z.NEG_ONE.pow(m.square().divide(p)));
      } else if (r.equals(ip3)) {
        sum = sum.subtract(Z.NEG_ONE.pow(m.square().divide(p)));
      }
    }
    return sum;
  }
}
