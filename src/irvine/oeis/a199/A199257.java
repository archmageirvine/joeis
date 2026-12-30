package irvine.oeis.a199;

import irvine.math.series.Series;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a162.A162286;

/**
 * A199257 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..2*n} C(2*n,k)^2 * x^k * A(x)^k]* x^n/n ).
 * @author Gregory Morse
 */
public class A199257 extends A162286 {

  /** Construct the sequence. */
  public A199257() {
    super((n, s) -> {
      Series<Z> sum = RING.zero();
      for (long k = 0; k <= 2 * n; ++k) {
        sum = RING.add(sum, RING.shift(RING.multiply(RING.pow(s, k), Binomial.binomial(2 * n, k).square()), k));
      }
      return sum;
    });
  }
}
