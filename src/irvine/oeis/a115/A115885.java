package irvine.oeis.a115;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000040;

/**
 * A115885 The n-th prime minus n gives a palindrome.
 * @author Gregory Morse
 */
public class A115885 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A115885() {
    super(1, 1, new A000040(), (k, n) -> Predicates.PALINDROME.is(n.subtract(k)));
  }
}
