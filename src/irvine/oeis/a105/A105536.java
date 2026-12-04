package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105536 Row sums of triangular matrix A105535, in which diagonal n equals A105535^(n+1) when flattened as read by rows.
 * rows.
 * @author Gregory Morse
 */
public class A105536 extends RowSumSequence {

  /** Construct the sequence. */
  public A105536() {
    super(new A105535());
  }
}
