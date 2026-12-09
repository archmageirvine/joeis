package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096519 Solutions to A096509[x]=8, the number of prime-powers [including primes] in neighborhood of x with Ceiling[Log[x]] radius, equals 8.
 * Ceiling[Log[x]] radius, equals 8.
 * @author Gregory Morse
 */
public class A096519 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096519() {
    super(1, 1, new A096509(), 8);
  }
}
