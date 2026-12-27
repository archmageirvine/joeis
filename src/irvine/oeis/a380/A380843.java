package irvine.oeis.a380;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A380843 Antidiagonal sums of the array A380841.
 * @author Gregory Morse
 */
public class A380843 extends RowSumSequence {

  /** Construct the sequence. */
  public A380843() {
    super(0, new A380841());
  }
}
