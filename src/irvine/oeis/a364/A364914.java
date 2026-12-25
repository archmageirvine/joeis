package irvine.oeis.a364;

import irvine.oeis.partition.SubsetLinearCombinationCounts;

/**
 * A364914 Number of subsets of {1..n} such that some element can be written as a nonnegative linear combination of the others.
 * @author Gregory Morse
 */
public class A364914 extends SubsetLinearCombinationCounts {

  /** Construct the sequence. */
  public A364914() {
    super(Count.REDUNDANT);
  }
}
