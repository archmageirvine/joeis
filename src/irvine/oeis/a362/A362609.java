package irvine.oeis.a362;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A362609 Number of integer partitions of n with more than one part of least multiplicity.
 * @author Gregory Morse
 */
public class A362609 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A362609() {
    super(0, false, p -> extremes(p, false) > 1);
  }
}
