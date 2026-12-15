package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360456
 * @author Gregory Morse
 */
public class A360456 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360456() {
    super(0, true, p -> median2(p) == runMedian2(p));
  }
}
