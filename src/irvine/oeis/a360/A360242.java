package irvine.oeis.a360;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A360242
 * @author Gregory Morse
 */
public class A360242 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A360242() {
    super(0, false, p -> compareMeans(p) != 0);
  }
}
