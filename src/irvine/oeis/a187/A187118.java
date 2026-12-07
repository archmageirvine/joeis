package irvine.oeis.a187;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A187118 Rows sums of triangle A187115.
 * @author Gregory Morse
 */
public class A187118 extends RowSumSequence {

  /** Construct the sequence. */
  public A187118() {
    super(2, new A187115());
  }
}
