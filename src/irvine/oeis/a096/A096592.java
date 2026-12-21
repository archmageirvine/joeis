package irvine.oeis.a096;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A096592 Row sums of triangle A096591, which shifts one place diagonally left and upward under the matrix square operation.
 * @author Gregory Morse
 */
public class A096592 extends RowSumSequence {

  /** Construct the sequence. */
  public A096592() {
    super(0, new A096591());
  }
}
