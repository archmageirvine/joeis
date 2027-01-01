package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359900 Number of strict odd-length integer partitions of n whose parts do not have the same mean as median.
 * @author Gregory Morse
 */
public class A359900 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359900() {
    super(0, false, p -> strict(p) && (p.length & 1) != 0 && sum(p) != (long) p.length * p[p.length / 2]);
  }
}
