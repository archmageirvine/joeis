package irvine.oeis.a294;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.oeis.triangle.ExponentialSeriesArray;

/**
 * A294951 Square array A(n,k), n &gt;= 0, k &gt;= 0, read by antidiagonals, where column k is the expansion of e.g.f.: exp(-Sum_{j&gt;=1} sigma_k(j) * x^j).
 * @author Gregory Morse
 */
public class A294951 extends ExponentialSeriesArray {

  /** Construct the sequence. */
  public A294951() {
    super(0, 0, 0, k -> exp(n -> n == 0 ? Q.ZERO : new Q(Jaguar.factor(n).sigma(k).negate())));
  }
}
