package irvine.oeis.a357;

import irvine.oeis.PartDivisorPartitions;

/**
 * A357311 Number of partitions of n into divisors of n that are smaller than sqrt(n).
 * @author Gregory Morse
 */
public class A357311 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A357311() {
    super(0, (n, d) -> d < n / d, Multiplicity.UNRESTRICTED);
  }
}
