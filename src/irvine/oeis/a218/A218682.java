package irvine.oeis.a218;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.gf.ImplicitSeriesSum;

/**
 * A218682 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n/n! * A(n*x)^n.
 * @author Gregory Morse
 */
public class A218682 extends ImplicitSeriesSum {

  /** Construct the sequence. */
  public A218682() {
    super(1, true, k -> new Q(k), (k, a) -> SQ.multiply(SQ.monomial(new Q(k).pow(exact(new
      Q(k)).longValueExact()).divide(new Q(Functions.FACTORIAL.z(exact(new Q(k)).longValueExact()))), 0),
      SQ.pow(SQ.substitute(a, SQ.multiply(SQ.monomial(new Q(k), 0), SQ.x())), exact(new Q(k)).longValueExact())));
  }
}
