package irvine.oeis.a091;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A091352 Row sums of triangle A091351, in which the k-th column lists the row sums of the k-th power of A091351 (when considered as a lower triangular matrix).
 * (when considered as a lower triangular matrix).
 * @author Gregory Morse
 */
public class A091352 extends RowSumSequence {

  /** Construct the sequence. */
  public A091352() {
    super(new A091351());
  }
}
