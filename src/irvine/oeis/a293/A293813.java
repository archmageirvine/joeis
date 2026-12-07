package irvine.oeis.a293;

import irvine.oeis.PartDivisorPartitions;

/**
 * A293813 Number of partitions of n into nontrivial divisors of n.
 * @author Gregory Morse
 */
public class A293813 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A293813() {
    super(0, (n, d) -> d > 1 && d < n, Multiplicity.UNRESTRICTED);
  }
}
