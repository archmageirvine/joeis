package irvine.oeis.a402;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A402486
 * @author Gregory Morse
 */
public class A402486 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A402486() {
    super(1, false, p -> p[0] <= (long) PartitionUtils.min(p) * p.length);
  }
}
