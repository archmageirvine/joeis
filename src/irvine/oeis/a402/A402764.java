package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.a002.A002144;

/**
 * A402764 Sum of the fourth powers of the legs minus the square of their product: a(n) = u^4 - u^2*v^2 + v^4, where u and v are the legs of the primitive Pythagorean triangle with hypotenuse A002144(n).
 * @author Sean A. Irvine
 */
public class A402764 extends A002144 {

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
        final Z u = x2.subtract(y2);
        final Z v = x.multiply(y).multiply2();
        return u.pow(4).add(v.pow(4)).subtract(u.square().multiply(v.square()));
      }
    }
  }
}

