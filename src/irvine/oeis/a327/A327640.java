package irvine.oeis.a327;

import irvine.oeis.PartDivisorPartitions;

/**
 * A327640 Number of partitions of n into divisors d of n such that n/d is odd.
 * @author Gregory Morse
 */
public class A327640 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A327640() {
    super(0, (n, d) -> (n / d & 1) != 0, Multiplicity.UNRESTRICTED);
  }
}
