package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002144;

/**
 * A402763 Pythagorean primes p for which the legs u and v of the primitive Pythagorean triangle with hypotenuse p give another Pythagorean prime q = u^4 - u^2*v^2 + v^4.
 * @author Sean A. Irvine
 */
public class A402763 extends FilterSequence {

  /** Construct the sequence. */
  public A402763() {
    super(1, new A002144(), p -> {
      long y = 0;
      while (true) {
        final Z y2 = Z.valueOf(++y).square();
        final Z x2 = p.subtract(y2);
        final Z[] xs = x2.sqrtAndRemainder();
        if (xs[1].isZero()) {
          final Z x = xs[0];
          final Z u = x2.subtract(y2);
          final Z v = x.multiply(y).multiply2();
          final Z q = u.pow(4).add(v.pow(4)).subtract(u.square().multiply(v.square()));
          return q.isProbablePrime();
        }
      }
    });
  }
}
