package irvine.oeis.a101;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A101982 Row sums of triangle A101980, which is the matrix logarithm of A008459 (squared entries of Pascal's triangle).
 * @author Gregory Morse
 */
public class A101982 extends RowSumSequence {

  /** Construct the sequence. */
  public A101982() {
    super(0, new A101980());
  }
}
