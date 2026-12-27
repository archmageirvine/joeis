package irvine.oeis.a177;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177403 G.f.: A(x) = Sum_{n&gt;=0} x^n*A(x)^(3*n*2^n/2).
 * @author Gregory Morse
 */
public class A177403 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177403() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, Q.THREE.multiply(new Q(k)).multiply(Q.TWO.pow(exact(new
      Q(k)).longValueExact())).divide(Q.TWO)));
  }
}
