package irvine.oeis.a111;

import irvine.oeis.FilterSequence;

/**
 * A111255 Primes in A111254.
 * @author Gregory Morse
 */
public class A111255 extends FilterSequence {

  /** Construct the sequence. */
  public A111255() {
    super(1, new A111254(), PRIME);
  }
}
