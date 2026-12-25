package irvine.oeis.a331;

import irvine.math.predicate.Predicates;
import irvine.math.z.Negabinary;
import irvine.oeis.FilterSequence;

/**
 * A331893 Positive numbers k such that both k and -k are a palindromes in negabinary representation.
 * @author Gregory Morse
 */
public class A331893 extends FilterSequence {

  /** Construct the sequence. */
  public A331893() {
    super(new A331892(), n -> Predicates.PALINDROME.is(2, Negabinary.bits(n)));
  }
}
