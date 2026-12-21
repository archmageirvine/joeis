package irvine.oeis.a135;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A135066 Primes p such that p^3 is a palindrome.
 * @author Gregory Morse
 */
public class A135066 extends FilterSequence {

  /** Construct the sequence. */
  public A135066() {
    super(1, new A000040(), p -> Predicates.PALINDROME.is(10, p.pow(3)));
  }
}
