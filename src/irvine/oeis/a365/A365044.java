package irvine.oeis.a365;

import irvine.oeis.partition.SubsetLinearCombinationCounts;

/**
 * A365044 Number of subsets of {1..n} whose greatest element cannot be written as a (strictly) positive linear combination of the others.
 * @author Gregory Morse
 */
public class A365044 extends SubsetLinearCombinationCounts {

  /** Construct the sequence. */
  public A365044() {
    super(Count.NOT_POSITIVE);
  }
}
