package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a002.A002144;

/**
 * A402461 Pythagorean primes p for which the legs u and v of the primitive Pythagorean triangle with hypotenuse p give another Pythagorean prime q = (p^4 + (u-v)^4)/2.
 * @author Sean A. Irvine
 */
public class A402461 extends A002144 {

  @Override
  public Z next() {
    while (true) {
      final Z p = super.next();
      long y = 0;
      while (true) {
        final Z y2 = Z.valueOf(++y).square();
        final Z x2 = p.subtract(y2);
        if (x2.compareTo(y2) < 0) {
          break;
        }
        final Z[] xs = x2.sqrtAndRemainder();
        if (xs[1].isZero()) {
          final Z x = xs[0];
          final Z u = x2.subtract(y2);
          final Z v = x.multiply(y).multiply2();
          final Z t = p.pow(4).add(u.subtract(v).pow(4)).divide2();
          if (t.isProbablePrime()) {
            return p;
          }
        }
      }
    }
  }
}

