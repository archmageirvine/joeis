package irvine.oeis.a331;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A331895 Positive numbers k such that the binary and negabinary representations of k and the negabinary representation of -k are all palindromic.
 * @author Gregory Morse
 */
public class A331895 extends FilterSequence {

  /** Construct the sequence. */
  public A331895() {
    super(new A331893(), n -> Predicates.PALINDROME.is(2, n));
  }
}
