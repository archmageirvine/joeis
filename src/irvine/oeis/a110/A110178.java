package irvine.oeis.a110;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;

/**
 * A110178 Composite numbers n such that the equation sigma(n)=sigma(k)+sigma(n-k) has no solution, where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A110178 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A110178() {
    super(1, 1, new A110176(), (n, v) -> v.isZero() && n > 1 && !Predicates.PRIME.is(n));
  }
}
