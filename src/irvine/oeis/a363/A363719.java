package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363719 Number of integer partitions of n satisfying (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363719 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363719() {
    super(1, false, p -> centered(p) && median2(p) == 2L * mode(p));
  }
}
