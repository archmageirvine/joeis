package irvine.oeis.a364;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364059 Number of integer partitions of n whose rounded mean is &gt; 1. Partitions with mean &gt;= 3/2.
 * @author Gregory Morse
 */
public class A364059 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364059() {
    super(0, false, p -> 2 * sum(p) >= 3L * p.length);
  }
}
