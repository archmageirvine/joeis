package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325766 Number of integer partitions of n covering an initial interval of positive integers and containing their own multiset of multiplicities (as a submultiset).
 * @author Gregory Morse
 */
public class A325766 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325766() {
    super(0, true, p -> initial(p) && containsRuns(p));
  }
}
