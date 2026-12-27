package irvine.oeis.a257;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;

/**
 * A257458 Indices of prime powers in A257339.
 * @author Gregory Morse
 */
public class A257458 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A257458() {
    super(1, 1, new A257339(), k -> k.isOne() || Predicates.PRIME_POWER.is(k));
  }
}
