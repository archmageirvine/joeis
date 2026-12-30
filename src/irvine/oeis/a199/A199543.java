package irvine.oeis.a199;

import irvine.math.series.Series;
import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A199543 G.f.: A(x) = Sum_{n&gt;=0} x^n * A(x)^(n*(n+1)/2) * (1 - A(x)^(n+1))/(1 - A(x)).
 * @author Gregory Morse
 */
public class A199543 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A199543() {
    super((k, s) -> {
      Series<Z> sum = RING.zero();
      for (long j = 0; j <= k; ++j) {
        sum = RING.add(sum, RING.pow(s, k * (k + 1) / 2 + j));
      }
      return sum;
    });
  }
}
