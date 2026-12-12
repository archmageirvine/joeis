package irvine.oeis.a211;

import irvine.oeis.PartDivisorPartitions;

/**
 * A211110 Number of partitions of n into divisors &gt; 1 of n.
 * @author Gregory Morse
 */
public class A211110 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A211110() {
    super(0, (n, d) -> d > 1, Multiplicity.UNRESTRICTED);
  }
}
