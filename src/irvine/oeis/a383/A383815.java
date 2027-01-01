package irvine.oeis.a383;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a380.A380943;

/**
 * A383815 Palindromic primes in A380943.
 * @author Gregory Morse
 */
public class A383815 extends FilterSequence {

  /** Construct the sequence. */
  public A383815() {
    super(1, new A380943(), n -> Predicates.PALINDROME.is(n) && n.isProbablePrime());
  }
}
