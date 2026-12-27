package irvine.oeis.a319;

import irvine.math.function.Functions;
import irvine.oeis.PartMultiplicityStatistics;

/**
 * A319160 Number of integer partitions of n whose multiplicities appear with relatively prime multiplicities.
 * @author Gregory Morse
 */
public class A319160 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A319160() {
    super(1, false, p -> Functions.GCD.i(runs(sortedRuns(p))) == 1);
  }
}
