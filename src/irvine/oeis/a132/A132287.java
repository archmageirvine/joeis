package irvine.oeis.a132;

import irvine.oeis.FilterSequence;

/**
 * A132287 Primes in A132286.
 * @author Gregory Morse
 */
public class A132287 extends FilterSequence {

  /** Construct the sequence. */
  public A132287() {
    super(1, new A132286(), PRIME);
  }
}
