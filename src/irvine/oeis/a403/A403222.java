package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002144;

/**
 * A403222 allocated for Edward Schmidt.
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
