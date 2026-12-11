package irvine.oeis.a298;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A298422 Number of rooted trees with n nodes in which all positive outdegrees are the same.
 * @author Gregory Morse
 */
public class A298422 extends RowSumSequence {

  /** Construct the sequence. */
  public A298422() {
    super(1, new A298426());
  }
}
