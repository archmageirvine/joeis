package irvine.oeis.a297;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A297630 Row sums of A297628.
 * @author Gregory Morse
 */
public class A297630 extends RowSumSequence {

  /** Construct the sequence. */
  public A297630() {
    super(0, new A297628());
  }
}
