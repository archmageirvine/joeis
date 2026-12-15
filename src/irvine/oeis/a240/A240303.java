package irvine.oeis.a240;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A240303
 * @author Gregory Morse
 */
public class A240303 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A240303() {
    super(0, false, p -> multiplicity(p, true) == PartitionUtils.minCount(p));
  }
}
