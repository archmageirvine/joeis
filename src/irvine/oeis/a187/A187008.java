package irvine.oeis.a187;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A187008 Row sums of triangle A187005.
 * @author Gregory Morse
 */
public class A187008 extends RowSumSequence {

  /** Construct the sequence. */
  public A187008() {
    super(1, new A187005());
  }
}
