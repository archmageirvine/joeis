package irvine.oeis.a263;

import irvine.oeis.PartDivisorPartitions;

/**
 * A263432 Number of partitions of n into divisors of n with at most one 1.
 * @author Gregory Morse
 */
public class A263432 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A263432() {
    super(1, (n, d) -> true, Multiplicity.SINGLE_ONE);
  }
}
