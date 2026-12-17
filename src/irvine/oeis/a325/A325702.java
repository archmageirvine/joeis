package irvine.oeis.a325;

import irvine.oeis.PartMultiplicityStatistics;

/**
 * A325702 Number of integer partitions of n containing their multiset of multiplicities (as a submultiset).
 * @author Gregory Morse
 */
public class A325702 extends PartMultiplicityStatistics {

  /** Construct the sequence. */
  public A325702() {
    super(0, true, p -> containsRuns(p));
  }
}
