package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102100 Row sums of triangular matrix A102098, which shifts upward to exclude the main diagonal under matrix cube.
 * @author Gregory Morse
 */
public class A102100 extends RowSumSequence {

  /** Construct the sequence. */
  public A102100() {
    super(0, new A102098());
  }
}
