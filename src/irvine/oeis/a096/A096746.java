package irvine.oeis.a096;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A096746 Row sums of triangle A096744, which shifts one place diagonally left and upward under the matrix cube operation.
 * @author Gregory Morse
 */
public class A096746 extends RowSumSequence {

  /** Construct the sequence. */
  public A096746() {
    super(0, new A096744());
  }
}
