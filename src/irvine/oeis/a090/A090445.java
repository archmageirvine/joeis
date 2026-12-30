package irvine.oeis.a090;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A090445 Row sums of triangle A090441.
 * @author Gregory Morse
 */
public class A090445 extends RowSumSequence {

  /** Construct the sequence. */
  public A090445() {
    super(-1, new A090441());
  }
}
