package irvine.oeis.a199;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A199544 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n^2) * (1 - A(x)^(2*n+1))/(1 - A(x)).
 * @author Gregory Morse
 */
public class A199544 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A199544() {
    super((k, s) -> {
      Series<Z> sum = RING.zero();
      for (long j = 0; j <= 2 * k; ++j) {
        sum = RING.add(sum, RING.pow(s, k * k + j));
      }
      return sum;
    });
  }
}
