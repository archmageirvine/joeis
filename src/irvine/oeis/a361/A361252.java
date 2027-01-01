package irvine.oeis.a361;

import irvine.oeis.FilterSequence;
import irvine.oeis.a239.A239237;

/**
 * A361252 Primes in A239237.
 * @author Gregory Morse
 */
public class A361252 extends FilterSequence {

  /** Construct the sequence. */
  public A361252() {
    super(1, new A239237(), PRIME);
  }
}
