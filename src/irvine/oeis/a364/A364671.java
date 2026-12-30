package irvine.oeis.a364;

import irvine.oeis.PartialSumSequence;

/**
 * A364671 Number of subsets of {1..n} containing all of their own first differences.
 * @author Gregory Morse
 */
public class A364671 extends PartialSumSequence {

  /** Construct the sequence. */
  public A364671() {
    super(0, new A364752());
  }
}
