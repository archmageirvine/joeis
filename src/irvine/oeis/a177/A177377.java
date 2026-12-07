package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A177377 G.f. satisfies: A(x) = Sum_{n&gt;=0} x^n*A(x)^Fibonacci(n).
 * @author Gregory Morse
 */
public class A177377 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A177377() {
    super(1, false, k -> new Q(k), (k, a) -> SQ.powE(a, new Q(Functions.FIBONACCI.z(exact(new Q(k)).longValueExact()))));
  }
}
