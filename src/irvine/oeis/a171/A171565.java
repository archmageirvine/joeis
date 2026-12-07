package irvine.oeis.a171;

import irvine.oeis.PartDivisorPartitions;

/**
 * A171565 Number of partitions of n into odd divisors of n.
 * @author Gregory Morse
 */
public class A171565 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A171565() {
    super(0, (n, d) -> (d & 1) != 0, Multiplicity.UNRESTRICTED);
  }
}
