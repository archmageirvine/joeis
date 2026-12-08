package irvine.oeis.a190;

import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A190791 G.f. satisfies: A(x) = 1 + Sum_{n&gt;=1} (A(x)^n + A(x)^-n) * x^(n^2).
 * @author Gregory Morse
 */
public class A190791 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A190791() {
    super(1, false, k -> new Q(k).pow(exact(new Q(2)).longValueExact()), (k, a) -> SQ.add(SQ.powE(a, new Q(k)), SQ.powE(a,
      new Q(k).negate())));
  }
}
