package irvine.oeis.a262;

import irvine.oeis.FilterSequence;

/**
 * A262377 Primes in A262358.
 * @author Gregory Morse
 */
public class A262377 extends FilterSequence {

  /** Construct the sequence. */
  public A262377() {
    super(1, new A262358(), PRIME);
  }
}
