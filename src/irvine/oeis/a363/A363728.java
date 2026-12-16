package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363728 Number of integer partitions of n that are not constant but satisfy (mean) = (median) = (mode), assuming there is a unique mode.
 * @author Gregory Morse
 */
public class A363728 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363728() {
    super(1, false, p -> p[0] != PartitionUtils.min(p) && centered(p) && median2(p) == 2L * mode(p));
  }
}
