package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325707 Number of integer partitions of n covering an initial interval of positive integers and containing all of their distinct multiplicities.
 * @author Gregory Morse
 */
public class A325707 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325707() {
    super(0, true, p -> initial(p) && multiplicity(p, true) <= p[0]);
  }
}
