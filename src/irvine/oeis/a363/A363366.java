package irvine.oeis.a363;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A363366 Antidiagonal sums of A363365.
 * @author Gregory Morse
 */
public class A363366 extends RowSumSequence {

  /** Construct the sequence. */
  public A363366() {
    super(1, new A363365());
  }
}
