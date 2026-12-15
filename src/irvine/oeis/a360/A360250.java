package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360250
 * @author Gregory Morse
 */
public class A360250 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360250() {
    super(0, false, p -> compareMeans(p) > 0);
  }
}
