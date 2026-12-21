package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityStatistics;
import irvine.oeis.PartitionFrequencies;

/**
 * A325252 Number of integer partitions of n with frequency depth floor(sqrt(n)).
 * @author Gregory Morse
 */
public class A325252 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325252() {
    super(0, true, p -> PartitionFrequencies.omega(p).length == Functions.SQRT.l(sum(p)));
  }
}
