package irvine.oeis.a352;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A352364 Row sums of A352363.
 * @author Gregory Morse
 */
public class A352364 extends RowSumSequence {

  /** Construct the sequence. */
  public A352364() {
    super(0, new A352363());
  }
}
