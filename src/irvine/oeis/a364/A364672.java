package irvine.oeis.a364;

import irvine.oeis.PartialSumSequence;

/**
 * A364672 Number of subsets of {1..n} not containing all of their own first differences.
 * @author Gregory Morse
 */
public class A364672 extends PartialSumSequence {

  /** Construct the sequence. */
  public A364672() {
    super(0, new A364753());
  }
}
