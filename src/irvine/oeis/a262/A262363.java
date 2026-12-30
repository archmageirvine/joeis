package irvine.oeis.a262;

import irvine.oeis.FilterSequence;

/**
 * A262363 Primes in A262356.
 * @author Gregory Morse
 */
public class A262363 extends FilterSequence {

  /** Construct the sequence. */
  public A262363() {
    super(1, new A262356(), PRIME);
  }
}
