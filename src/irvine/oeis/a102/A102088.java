package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102088 Row sums of triangular matrix A102086, which shifts upward to exclude the main diagonal under matrix square.
 * @author Gregory Morse
 */
public class A102088 extends RowSumSequence {

  /** Construct the sequence. */
  public A102088() {
    super(0, new A102086());
  }
}
