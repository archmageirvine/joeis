package irvine.oeis.a390;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A390746
 * @author Gregory Morse
 */
public class A390746 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A390746() {
    super(1, false, p -> strict(p) && ((p[0] ^ PartitionUtils.min(p)) & 1) != 0);
  }
}
