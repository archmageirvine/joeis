package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111552 Row sums of triangle A111544.
 * @author Gregory Morse
 */
public class A111552 extends RowSumSequence {

  /** Construct the sequence. */
  public A111552() {
    super(0, new A111544());
  }
}
