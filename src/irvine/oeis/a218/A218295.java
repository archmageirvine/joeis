package irvine.oeis.a218;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A218295 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} 2*x^n * A(x)^(3*n^2).
 * @author Gregory Morse
 */
public class A218295 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A218295() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(Q.TWO, 0), SQ.powE(a, Q.THREE.multiply(new
      Q(k).pow(exact(Q.TWO).longValueExact())))));
  }
}
