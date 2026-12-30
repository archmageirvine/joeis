package irvine.oeis.a385;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A385125 Number of rooted ordered trees with n non-root nodes all labeled with numbers greater than 0 such that the labels of all groups of sibling nodes cover the same initial interval.
 * @author Gregory Morse
 */
public class A385125 extends RowSumSequence {

  /** Construct the sequence. */
  public A385125() {
    super(0, new A385123());
  }
}
