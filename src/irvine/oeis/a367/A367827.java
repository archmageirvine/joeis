package irvine.oeis.a367;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A367827 Antidiagonal sums of A367825.
 * @author Gregory Morse
 */
public class A367827 extends RowSumSequence {

  /** Construct the sequence. */
  public A367827() {
    super(0, new A367825());
  }
}
