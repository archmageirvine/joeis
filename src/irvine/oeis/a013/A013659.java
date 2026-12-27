package irvine.oeis.a013;

import irvine.math.group.QuadraticFieldUtils;
import irvine.math.z.Z;
import irvine.oeis.a000.A000037;

/**
 * A013659 Initialized continued fraction for sqrt(n-th nonsquare) has period (1,a(n)).
 * @author Gregory Morse
 */
public class A013659 extends A000037 {

  @Override
  public Z next() {
    // The period matrix for (1,a) has trace a+2 and determinant 1.
    // Use the least positive solution of (a+2)^2 - d y^2 = 4.
    final Z n = super.next();
    final Z d = n.mod(4) < 2 ? n : n.multiply(4);
    final Z[] t = QuadraticFieldUtils.fundamentalUnitPair(d);
    final Z u2 = t[0].square();
    return u2.compareTo(d.multiply(t[1].square())) < 0 ? u2 : t[0].subtract(2);
  }
}
