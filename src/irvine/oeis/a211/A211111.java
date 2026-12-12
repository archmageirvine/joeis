package irvine.oeis.a211;

import irvine.oeis.PartDivisorPartitions;

/**
 * A211111 Number of partitions of n into distinct divisors &gt; 1 of n.
 * @author Gregory Morse
 */
public class A211111 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A211111() {
    super(0, (n, d) -> d > 1, Multiplicity.DISTINCT);
  }
}
