package irvine.oeis.a371;

import irvine.oeis.PartitionDivisorCounts;

/**
 * A371173 Number of integer partitions of n with fewer parts than distinct divisors of parts.
 * @author Gregory Morse
 */
public class A371173 extends PartitionDivisorCounts {

  /** Construct the sequence. */
  public A371173() {
    super(0, false, p -> p.length < divisors(p));
  }
}
