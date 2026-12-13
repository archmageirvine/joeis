package irvine.oeis.a107;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A107268 Sums of antidiagonals of A107267.
 * @author Gregory Morse
 */
public class A107268 extends RowSumSequence {

  /** Construct the sequence. */
  public A107268() {
    super(0, new A107267());
  }
}
