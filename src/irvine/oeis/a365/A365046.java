package irvine.oeis.a365;

import irvine.oeis.partition.SubsetLinearCombinationCounts;

/**
 * A365046 Number of subsets of {1..n} containing n such that some element can be written as a nonnegative linear combination of the others.
 * @author Gregory Morse
 */
public class A365046 extends SubsetLinearCombinationCounts {

  /** Construct the sequence. */
  public A365046() {
    super(Count.REDUNDANT_ENDPOINT);
  }
}
