package irvine.oeis.a102;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A102923 Row sums of triangle A102920, which equals the matrix square of A102098.
 * @author Gregory Morse
 */
public class A102923 extends RowSumSequence {

  /** Construct the sequence. */
  public A102923() {
    super(0, new A102920());
  }
}
