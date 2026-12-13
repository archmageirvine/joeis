package irvine.oeis.a391;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a115.A115873;

/**
 * A391728 Terms of A115873 that are not binary palindromes, in the order of appearance, including duplicates.
 * @author Gregory Morse
 */
public class A391728 extends FilterSequence {

  /** Construct the sequence. */
  public A391728() {
    super(1, new A115873(), v -> !Predicates.PALINDROME.is(2, v));
  }
}
