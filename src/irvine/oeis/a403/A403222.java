package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002144;

/**
 * A403222 Pythagorean primes p for which one generalized Lucas recurrence step (u, v) -&gt; (2*v, 3*(u+v)) on the longer leg u and shorter leg v of the primitive Pythagorean triangle with hypotenuse p gives another Pythagorean prime q = (4*v^2 + 9*(u+v)^2)/gcd(3,v)^2.
 * @author Sean A. Irvine
 */
public class A403222 extends FilterSequence {

  /** Construct the sequence. */
  public A403222() {
    super(1, new A002144(), p -> {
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
          final Z q = v.square().multiply(4).add(u.add(v).square().multiply(9)).divide(c.square());
          return q.isProbablePrime();
        }
      }
    });
  }
}
