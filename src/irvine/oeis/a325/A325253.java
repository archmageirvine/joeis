package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325253 Number of integer partitions of n with adjusted frequency depth ceiling(sqrt(n)).
 * @author Gregory Morse
 */
public class A325253 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325253() {
    super(0, true, p -> PartitionFrequencies.omega(p).length == Functions.CEIL_SQRT.l(sum(p)));
  }
}
