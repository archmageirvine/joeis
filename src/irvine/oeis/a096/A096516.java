package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096516 Solutions to A096509[x]=5; number of prime-powers [including primes] in the neighborhood of x with Ceiling[Log[x]] radius equals 5.
 * Ceiling[Log[x]] radius equals 5.
 * @author Gregory Morse
 */
public class A096516 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096516() {
    super(1, 1, new A096509(), 5);
  }
}
