package irvine.oeis.a339;

import irvine.oeis.PartDivisorPartitions;

/**
 * A339243 Number of partitions of n into divisors of n where every part appears at least 2 times.
 * @author Gregory Morse
 */
public class A339243 extends PartDivisorPartitions {

  /** Construct the sequence. */
  public A339243() {
    super(1, (n, d) -> true, Multiplicity.REPEATED);
  }
}
