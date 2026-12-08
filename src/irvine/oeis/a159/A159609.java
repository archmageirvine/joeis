package irvine.oeis.a159;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A159609 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^(2^n).
 * @author Gregory Morse
 */
public class A159609 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A159609() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(2).pow(exact(new Q(k)).longValueExact())));
  }
}
