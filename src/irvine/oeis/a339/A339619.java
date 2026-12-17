package irvine.oeis.a339;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A339619 Number of integer partitions of n with no 1's and a part divisible by all the other parts.
 * @author Gregory Morse
 */
public class A339619 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A339619() {
    super(0, true, p -> p[p.length - 1] > 1 && greatestMultiple(p));
  }
}
