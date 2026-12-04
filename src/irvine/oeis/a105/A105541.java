package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105541 Row sums of triangular matrix A105540, in which column n equals A105540^(n+1) when flattened as read by rows.
 * rows.
 * @author Gregory Morse
 */
public class A105541 extends RowSumSequence {

  /** Construct the sequence. */
  public A105541() {
    super(new A105540());
  }
}
