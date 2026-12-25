package irvine.oeis.a331;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A331894 Positive numbers such that both their binary and negabinary representations are palindromic.
 * @author Gregory Morse
 */
public class A331894 extends FilterSequence {

  /** Construct the sequence. */
  public A331894() {
    super(new A331891(), n -> Predicates.PALINDROME.is(2, n));
  }
}
