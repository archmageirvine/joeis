package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096513 Numbers k such that A096509(k) = 2; i.e., the number of prime powers (including primes) in the neighborhood of k with radius ceiling(log(k)) is 2.
 * neighborhood of k with radius ceiling(log(k)) is 2.
 * @author Gregory Morse
 */
public class A096513 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096513() {
    super(1, 1, new A096509(), 2);
  }
}
