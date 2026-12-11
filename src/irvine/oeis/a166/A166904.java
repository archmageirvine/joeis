package irvine.oeis.a166;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A166904 Row sums of triangle A166900.
 * @author Gregory Morse
 */
public class A166904 extends RowSumSequence {

  /** Construct the sequence. */
  public A166904() {
    super(0, new A166900());
  }
}
