package irvine.oeis.a341;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A341380 G.f. A(x) satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^n / (1 - x^(2*n+1)/A(x)).
 * @author Gregory Morse
 */
public class A341380 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A341380() {
    super((k, s) -> {
      final Series<Z> t = RING.divide(RING.pow(s, k + 1), RING.subtract(s, RING.shift(RING.one(), 2 * k + 1)));
      return k == 1 ? RING.add(t, RING.inverse(RING.subtract(s, RING.x()))) : t;
    });
  }
}
