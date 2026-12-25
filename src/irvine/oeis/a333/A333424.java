package irvine.oeis.a333;

import irvine.oeis.FilterSequence;

/**
 * A333424 Primes that are palindromes in primorial base.
 * @author Gregory Morse
 */
public class A333424 extends FilterSequence {

  /** Construct the sequence. */
  public A333424() {
    super(1, new A333423(), PRIME);
  }
}
