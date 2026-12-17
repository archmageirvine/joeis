package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371132 Number of integer partitions of n with fewer distinct parts than distinct divisors of parts.
 * @author Gregory Morse
 */
public class A371132 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371132() {
    super(0, false, p -> !closed(p));
  }
}
