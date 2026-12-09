package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096518 Solutions to A096509[x]=7; number of prime-powers [including primes] in the neighborhood of x with Ceiling[Log[x]] radius equals 7.
 * Ceiling[Log[x]] radius equals 7.
 * @author Gregory Morse
 */
public class A096518 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096518() {
    super(1, 1, new A096509(), 7);
  }
}
