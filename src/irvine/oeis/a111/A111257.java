package irvine.oeis.a111;

import irvine.oeis.FilterSequence;

/**
 * A111257 Primes in A111256.
 * @author Gregory Morse
 */
public class A111257 extends FilterSequence {

  /** Construct the sequence. */
  public A111257() {
    super(1, new A111256(), PRIME);
  }
}
