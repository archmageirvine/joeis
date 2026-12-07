package irvine.oeis.a191;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A191799 G.f. A(x) satisfies: A(x) = 1 + Sum_{n&gt;=1} x^n*A(x)^(n!).
 * @author Gregory Morse
 */
public class A191799 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A191799() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Functions.FACTORIAL.z(exact(new Q(k)).longValueExact()))));
  }
}
