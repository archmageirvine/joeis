package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391227
 * @author Gregory Morse
 */
public class A391227 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391227() {
    super(1, false, p -> strict(p) && ((p[0] ^ PartitionUtils.min(p)) & 1) == 0);
  }
}
