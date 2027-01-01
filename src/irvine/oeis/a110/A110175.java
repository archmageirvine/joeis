package irvine.oeis.a110;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;

/**
 * A110175 Composite numbers k such that the equation phi(k)=phi(m)+phi(k-m) has no solution with 0 &lt; m &lt; k, where phi is Euler's totient function.
 * @author Gregory Morse
 */
public class A110175 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A110175() {
    super(1, 1, new A110173(), (n, v) -> v.isZero() && n > 1 && !Predicates.PRIME.is(n));
  }
}
