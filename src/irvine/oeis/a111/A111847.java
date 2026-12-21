package irvine.oeis.a111;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A111847 Row sums of triangle A111845, which shifts columns left and up under matrix 4th power.
 * @author Gregory Morse
 */
public class A111847 extends RowSumSequence {

  /** Construct the sequence. */
  public A111847() {
    super(0, new A111845());
  }
}
