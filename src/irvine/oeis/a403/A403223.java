package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a002.A002144;

/**
 * A403223 Sum of two squares obtained by one generalized Lucas recurrence step on Pythagorean legs: a(n) = (4*v^2 + 9*(u+v)^2)/gcd(3,v)^2, where u and v are the longer and shorter legs of the primitive Pythagorean triangle with hypotenuse A002144(n).
 * @author Sean A. Irvine
 */
public class A403223 extends A002144 {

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
        final Z c = Functions.GCD.z(Z.THREE, v);
        return v.square().multiply(4).add(u.add(v).square().multiply(9)).divide(c.square());
      }
    }
  }
}
