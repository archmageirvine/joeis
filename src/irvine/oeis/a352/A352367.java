package irvine.oeis.a352;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A352367 Row sums of A352366.
 * @author Gregory Morse
 */
public class A352367 extends RowSumSequence {

  /** Construct the sequence. */
  public A352367() {
    super(0, new A352366());
  }
}
