package irvine.oeis.a374;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A374442 Row sums of A374443.
 * @author Gregory Morse
 */
public class A374442 extends RowSumSequence {

  /** Construct the sequence. */
  public A374442() {
    super(0, new A374443());
  }
}
