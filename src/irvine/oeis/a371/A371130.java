package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371130 Number of integer partitions of n such that the number of parts is equal to the number of distinct divisors of parts.
 * @author Gregory Morse
 */
public class A371130 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371130() {
    super(0, true, p -> p.length == divisors(p));
  }
}
