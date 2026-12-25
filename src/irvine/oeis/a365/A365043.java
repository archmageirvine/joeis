package irvine.oeis.a365;

import irvine.oeis.partition.SubsetLinearCombinationCounts;

/**
 * A365043 Number of subsets of {1..n} whose greatest element can be written as a (strictly) positive linear combination of the others.
 * @author Gregory Morse
 */
public class A365043 extends SubsetLinearCombinationCounts {

  /** Construct the sequence. */
  public A365043() {
    super(Count.POSITIVE);
  }
}
