package irvine.oeis.a101;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A101484 Row sums of triangular matrix A101479, in which row n equals row (n-1) of A101479^(n-1) followed by '1'.
 * @author Gregory Morse
 */
public class A101484 extends RowSumSequence {

  /** Construct the sequence. */
  public A101484() {
    super(0, new A101479());
  }
}
