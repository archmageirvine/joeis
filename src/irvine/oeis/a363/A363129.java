package irvine.oeis.a363;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A363129 Number of integer partitions of n with a unique non-co-mode.
 * @author Gregory Morse
 */
public class A363129 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A363129() {
    super(0, false, p -> extremes(p, false) + 1 == PartitionUtils.distinctCount(p));
  }
}
