package irvine.oeis.a239;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239142 Number of strict partitions of n having standard deviation sigma &gt; 1.
 * @author Gregory Morse
 */
public class A239142 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239142() {
    super(1, false, p -> strict(p) && deviation(p, 1) > 0);
  }
}
