package irvine.oeis.a128;

import irvine.oeis.FilterSequence;

/**
 * A128491 Primes in A128490.
 * @author Gregory Morse
 */
public class A128491 extends FilterSequence {

  /** Construct the sequence. */
  public A128491() {
    super(1, new A128490(), v -> v.isProbablePrime());
  }
}
