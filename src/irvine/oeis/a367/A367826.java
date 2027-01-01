package irvine.oeis.a367;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A367826 Antidiagonal sums of A367824.
 * @author Gregory Morse
 */
public class A367826 extends RowSumSequence {

  /** Construct the sequence. */
  public A367826() {
    super(0, new A367824());
  }
}
