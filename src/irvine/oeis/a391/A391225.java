package irvine.oeis.a391;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A391225
 * @author Gregory Morse
 */
public class A391225 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A391225() {
    super(1, false, p -> ((p[0] ^ PartitionUtils.min(p)) & 1) == 0);
  }
}
