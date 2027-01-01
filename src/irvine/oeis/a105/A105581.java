package irvine.oeis.a105;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A105581 Primes whose indices are palindromic.
 * @author Gregory Morse
 */
public class A105581 extends FilterSequence {

  /** Construct the sequence. */
  public A105581() {
    super(1, new A000040(), (n, p) -> Predicates.PALINDROME.is(n));
  }
}
