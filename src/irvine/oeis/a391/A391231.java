package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391231
 * @author Gregory Morse
 */
public class A391231 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391231() {
    super(1, false, p -> strict(p) && (p[0] & PartitionUtils.min(p) & 1) == 0);
  }
}
