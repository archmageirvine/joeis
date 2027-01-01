package irvine.oeis.a179;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A179434 Row sums of triangle A179430.
 * @author Gregory Morse
 */
public class A179434 extends RowSumSequence {

  /** Construct the sequence. */
  public A179434() {
    super(0, new A179430());
  }
}
