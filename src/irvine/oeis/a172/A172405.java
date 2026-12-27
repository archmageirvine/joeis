package irvine.oeis.a172;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A172405 G.f. satisfies: A(x) = G(x*A(x)) where G(x) = A(x/G(x)) = Sum_{n&gt;=0} x^(n(n+1)/2)*(1+x)^n.
 * @author Gregory Morse
 */
public class A172405 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A172405() {
    super(1, false, k -> new Q(k).multiply(new Q(k).add(Q.ONE)).divide(Q.TWO), (k, a) -> SQ.multiply(SQ.powE(a, new
      Q(k).multiply(new Q(k).add(Q.ONE)).divide(Q.TWO)), SQ.pow(SQ.add(SQ.monomial(Q.ONE, 0),
      SQ.multiply(SQ.x(), a)), exact(new Q(k)).longValueExact())));
  }
}
