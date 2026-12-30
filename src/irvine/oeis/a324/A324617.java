package irvine.oeis.a324;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A324617 G.f. A(x) satisfies: 1 + x = Sum_{n&gt;=0} x^n*(A(x)^n + 1)^n/(1 + x*A(x)^n)^(n+1).
 * @author Gregory Morse
 */
public class A324617 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A324617() {
    super((k, a) -> {
      final Series<Z> b = RING.pow(a, k + 1);
      final Series<Z> den = RING.add(RING.one(), RING.shift(b, 1));
      final Series<Z> t = RING.divide(RING.pow(RING.divide(RING.add(b, RING.one()), den), k + 1), den);
      if (k > 1) {
        return RING.negate(t);
      }
      // Isolate 1+x*A in the first two summands and divide the remainder by x^2.
      final Series<Z> u = RING.add(RING.one(), RING.shift(a, 1));
      final Series<Z> num = RING.multiply(RING.multiply(a, RING.add(a, RING.one())), RING.add(u, RING.one()));
      return RING.subtract(RING.divide(num, RING.pow(u, 2)), RING.add(t, RING.divide(RING.one(), RING.add(RING.one(), RING.x()))));
    });
  }
}
