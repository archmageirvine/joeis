package irvine.oeis.a221;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A221586 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n*(n+1)/2) / Product_{k=1..n} (1 + x*A(x)^k).
 * @author Gregory Morse
 */
public class A221586 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A221586() {
    super((k, s) -> {
      Series<Z> product = RING.one();
      for (long j = 1; j <= k; ++j) {
        product = RING.multiply(product, RING.add(RING.one(), RING.shift(RING.pow(s, j), 1)));
      }
      return RING.divide(RING.pow(s, k * (k + 1) / 2), product);
    });
  }
}
