package irvine.oeis.a372;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A372350 Number of circuits in the linear matroid M[A] where A is the n X 2^n-1 matrix whose columns are the nonzero vectors in GF(2)^n.
 * @author Gregory Morse
 */
public class A372350 extends RowSumSequence {

  /** Construct the sequence. */
  public A372350() {
    super(2, new A372230());
  }
}
