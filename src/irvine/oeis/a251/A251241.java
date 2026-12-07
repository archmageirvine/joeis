package irvine.oeis.a251;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a098.A098550;

/**
 * A251241 Indices of prime powers in A098550.
 * @author Gregory Morse
 */
public class A251241 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A251241() {
    super(1, 1, new A098550(), k -> k.isOne() || Predicates.PRIME_POWER.is(k));
  }
}
