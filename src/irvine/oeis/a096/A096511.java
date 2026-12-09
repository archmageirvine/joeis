package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096511 Numbers k such that A096509(k) = 0; i.e., the number of prime powers (including primes) in the neighborhood of k with radius ceiling(log(k)) is 0.
 * neighborhood of k with radius ceiling(log(k)) is 0.
 * @author Gregory Morse
 */
public class A096511 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096511() {
    super(1, 1, new A096509(), 0);
  }
}
