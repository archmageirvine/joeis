package irvine.oeis.a391;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a115.A115873;

/**
 * A391727 Numbers k such that A115873(k) is not a binary palindrome (in A006995).
 * @author Gregory Morse
 */
public class A391727 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A391727() {
    super(1, 1, new A115873(), v -> !Predicates.PALINDROME.is(2, v));
  }
}
