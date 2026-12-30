package irvine.oeis.a352;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A352370 Row sums of A352369.
 * @author Gregory Morse
 */
public class A352370 extends RowSumSequence {

  /** Construct the sequence. */
  public A352370() {
    super(0, new A352369());
  }
}
