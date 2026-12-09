package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096515 Solutions to A096509[x]=4; number of prime-powers [including primes] in the neighborhood of x with Ceiling[Log[x]] radius equals 4.
 * Ceiling[Log[x]] radius equals 4.
 * @author Gregory Morse
 */
public class A096515 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096515() {
    super(1, 1, new A096509(), 4);
  }
}
