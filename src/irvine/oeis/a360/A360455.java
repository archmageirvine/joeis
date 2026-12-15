package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360455
 * @author Gregory Morse
 */
public class A360455 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360455() {
    super(0, true, p -> median2(distinct(p)) == runMedian2(p));
  }
}
