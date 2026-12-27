package irvine.oeis.a400;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A400176 Antidiagonal sums of the array A400175.
 * @author Gregory Morse
 */
public class A400176 extends RowSumSequence {

  /** Construct the sequence. */
  public A400176() {
    super(0, new A400175());
  }
}
