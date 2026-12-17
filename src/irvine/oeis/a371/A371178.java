package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371178 Number of integer partitions of n containing all divisors of all parts.
 * @author Gregory Morse
 */
public class A371178 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371178() {
    super(0, true, PartitionDivisorCounts::closed);
  }
}
