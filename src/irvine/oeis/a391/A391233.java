package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391233
 * @author Gregory Morse
 */
public class A391233 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391233() {
    super(1, false, p -> strict(p) && ((p[0] | PartitionUtils.min(p)) & 1) == 0);
  }
}
