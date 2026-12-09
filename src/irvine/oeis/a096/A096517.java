package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096517 Solutions to A096509[x]=6; number of prime-powers [including primes] in the neighborhood of x with Ceiling[Log[x]] radius equals 6.
 * Ceiling[Log[x]] radius equals 6.
 * @author Gregory Morse
 */
public class A096517 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096517() {
    super(1, 1, new A096509(), 6);
  }
}
