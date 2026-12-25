package irvine.oeis.a323;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A323613 Antidiagonal sums of A323182.
 * @author Gregory Morse
 */
public class A323613 extends RowSumSequence {

  /** Construct the sequence. */
  public A323613() {
    super(0, new A323182());
  }
}
