package irvine.oeis.a293;

import irvine.oeis.PartDivisorPartitions;

/**
 * A293814 Number of partitions of n into distinct nontrivial divisors of n.
 * @author Gregory Morse
 */
public class A293814 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A293814() {
    super(0, (n, d) -> d > 1 && d < n, Multiplicity.DISTINCT);
  }
}
