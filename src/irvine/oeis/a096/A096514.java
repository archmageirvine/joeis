package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096514 Solutions to A096509[x]=3; number of prime-powers [including primes] in the neighborhood of x with Ceiling[Log[x]] radius equals 3.
 * Ceiling[Log[x]] radius equals 3.
 * @author Gregory Morse
 */
public class A096514 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096514() {
    super(1, 1, new A096509(), 3);
  }
}
