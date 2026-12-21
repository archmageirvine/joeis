package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102104 Row sums of triangular matrix A102101, which shifts upward to exclude the main diagonal under matrix fourth power.
 * @author Gregory Morse
 */
public class A102104 extends RowSumSequence {

  /** Construct the sequence. */
  public A102104() {
    super(0, new A102101());
  }
}
