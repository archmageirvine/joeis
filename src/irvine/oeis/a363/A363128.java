package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A363128 Number of integer partitions of n with more than one non-co-mode.
 * @author Gregory Morse
 */
public class A363128 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A363128() {
    super(0, false, p -> extremes(p, false) + 1 < PartitionUtils.distinctCount(p));
  }
}
