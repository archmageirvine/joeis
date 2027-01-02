package irvine.oeis.a404;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a002.A002144;

/**
 * A404059 allocated for Edward Schmidt.
 * @author Sean A. Irvine
 */
public class A404059 extends A002144 {

  @Override
  public Z next() {
    final Z p = super.next();
    long y = 0;
    while (true) {
      final Z y2 = Z.valueOf(++y).square();
      final Z x2 = p.subtract(y2);
      final Z[] xs = x2.sqrtAndRemainder();
      if (xs[1].isZero()) {
        final Z x = xs[0];
        Z u = x2.subtract(y2);
        Z v = x.multiply(y).multiply2();
        if (u.compareTo(v) < 0) {
          final Z t = u;
          u = v;
          v = t;
        }
        final Z c = Functions.GCD.z(Z.TWO, v);
        return u.square().add(u.add(v).square()).divide(c).multiply(p);
      }
    }
  }
}
