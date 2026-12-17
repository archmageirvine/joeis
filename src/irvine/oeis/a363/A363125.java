package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A363125 Number of integer partitions of n with a unique non-mode.
 * @author Gregory Morse
 */
public class A363125 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A363125() {
    super(0, false, p -> extremes(p, true) + 1 == PartitionUtils.distinctCount(p));
  }
}
