package irvine.oeis.a192;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A192768 G.f. satisfies: A(x) = Product_{n&gt;=1} 1/(1 - x^n*A(x)^(n^2)).
 * @author Gregory Morse
 */
public class A192768 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A192768() {
    super((k, s) -> {
      // Group the nonempty partitions by largest part k.
      Series<Z> product = RING.one();
      for (long j = 1; j <= k; ++j) {
        product = RING.multiply(product, RING.subtract(RING.one(), RING.shift(RING.pow(s, j * j), j)));
      }
      return RING.divide(RING.pow(s, k * k), product);
    });
  }
}
