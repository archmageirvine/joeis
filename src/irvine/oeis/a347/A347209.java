package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A347209 Emirps in both base 2 and base 10.
 * @author Gregory Morse
 */
public class A347209 extends FilterSequence {

  /** Construct the sequence. */
  public A347209() {
    super(1, new A000040(), n -> Predicates.EMIRP.is(n) && !Predicates.PALINDROME.is(2, n) && Functions.REVERSE.z(2, n).isProbablePrime());
  }
}
