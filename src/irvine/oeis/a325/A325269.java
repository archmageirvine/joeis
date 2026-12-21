package irvine.oeis.a325;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325269 Number of integer partitions of n with 2 distinct parts or at least 3 parts.
 * @author Gregory Morse
 */
public class A325269 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325269() {
    super(0, false, p -> p.length >= 3 || PartitionUtils.distinctCount(p) == 2);
  }
}
