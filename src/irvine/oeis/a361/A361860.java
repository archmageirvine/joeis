package irvine.oeis.a361;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A361860
 * @author Gregory Morse
 */
public class A361860 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A361860() {
    super(1, false, p -> median2(p) == 2L * PartitionUtils.min(p));
  }
}
