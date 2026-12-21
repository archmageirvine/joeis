package irvine.oeis.a339;

import irvine.oeis.FilterSequence;

/**
 * A339989 Primes that are the sum of an even square s and an odd square t such that 0 &lt; s &lt; t.
 * @author Gregory Morse
 */
public class A339989 extends FilterSequence {

  /** Construct the sequence. */
  public A339989() {
    super(1, new A339956(), PRIME);
  }
}
