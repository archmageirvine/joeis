package irvine.oeis.a364;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A364062 Number of integer partitions of n with unique co-mode 1.
 * @author Gregory Morse
 */
public class A364062 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A364062() {
    super(0, false, p -> p[p.length - 1] == 1 && PartitionUtils.count(p, 1) == multiplicity(p, false) && extremes(p, false) == 1);
  }
}
