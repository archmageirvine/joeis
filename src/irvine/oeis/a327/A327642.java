package irvine.oeis.a327;

import irvine.oeis.PartDivisorPartitions;

/**
 * A327642 Number of partitions of n into divisors of n that are at most sqrt(n).
 * @author Gregory Morse
 */
public class A327642 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A327642() {
    super(0, (n, d) -> d <= n / d, Multiplicity.UNRESTRICTED);
  }
}
