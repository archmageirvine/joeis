package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363725 Number of integer partitions of n with a different mean, median, and mode, assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363725 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363725() {
    super(0, false, p -> mode(p) != 0 && !centered(p) && sum(p) != (long) mode(p) * p.length && median2(p) != 2L * mode(p));
  }
}
