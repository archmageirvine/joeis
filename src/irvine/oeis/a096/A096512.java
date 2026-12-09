package irvine.oeis.a096;

import irvine.oeis.FilterPositionSequence;

/**
 * A096512 Numbers k such that A096509(k) = 1; i.e., the number of prime powers (including primes) in the neighborhood of k with radius ceiling(log(k)) is 1.
 * neighborhood of k with radius ceiling(log(k)) is 1.
 * @author Gregory Morse
 */
public class A096512 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A096512() {
    super(1, 1, new A096509(), 1);
  }
}
