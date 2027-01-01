package irvine.oeis.a247;

import irvine.oeis.FilterSequence;
import irvine.oeis.a003.A003714;

/**
 * A247068 Primes whose base-2 expansion has no two consecutive 1's.
 * @author Gregory Morse
 */
public class A247068 extends FilterSequence {

  /** Construct the sequence. */
  public A247068() {
    super(1, new A003714(), PRIME);
  }
}
