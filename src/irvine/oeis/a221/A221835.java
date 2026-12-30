package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A221835 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n / Product_{k=1..n} (x + A(-x)^k).
 * @author Gregory Morse
 */
public class A221835 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A221835() {
    super((k, s) -> {
      final Series<Z> t = RING.substitute(s, RING.negate(RING.x()));
      Series<Z> product = RING.one();
      for (long j = 1; j <= k; ++j) {
        product = RING.multiply(product, RING.add(RING.x(), RING.pow(t, j)));
      }
      return RING.inverse(product);
    });
  }
}
