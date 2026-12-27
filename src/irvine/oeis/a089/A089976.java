package irvine.oeis.a089;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A089976 Antidiagonal sums of array A089975.
 * @author Gregory Morse
 */
public class A089976 extends RowSumSequence {

  /** Construct the sequence. */
  public A089976() {
    super(0, new A089975());
  }
}
