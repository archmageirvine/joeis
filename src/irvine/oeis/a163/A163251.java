package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a174.A174069;

/**
 * A163251 Primes that are sum of (at least two) consecutive squares.
 * @author Gregory Morse
 */
public class A163251 extends FilterSequence {

  /** Construct the sequence. */
  public A163251() {
    super(1, new A174069(), PRIME);
  }
}
