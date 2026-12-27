package irvine.oeis.a357;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A357417 Row sums of the triangular array A357431.
 * @author Gregory Morse
 */
public class A357417 extends RowSumSequence {

  /** Construct the sequence. */
  public A357417() {
    super(1, new A357431());
  }
}
