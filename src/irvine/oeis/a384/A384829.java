package irvine.oeis.a384;

import irvine.math.predicate.Predicates;
import irvine.oeis.gf.ImplicitOrdinarySum;

/**
 * A384829 G.f. satisfies A(x) = Sum_{n&gt;=0} x^(n*(n+1)/2) * A(x)^(n*(n+1)).
 * @author Gregory Morse
 */
public class A384829 extends ImplicitOrdinarySum {

  /** Construct the sequence. */
  public A384829() {
    super((k, s) -> Predicates.SQUARE.is(8 * k + 1) ? RING.pow(s, 2 * k) : RING.zero());
  }
}
