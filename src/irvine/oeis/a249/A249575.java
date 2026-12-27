package irvine.oeis.a249;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a084.A084937;

/**
 * A249575 Indices of prime powers in A084937.
 * @author Gregory Morse
 */
public class A249575 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A249575() {
    super(1, 1, new A084937(), k -> k.isOne() || Predicates.PRIME_POWER.is(k));
  }
}
