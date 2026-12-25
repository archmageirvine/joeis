package irvine.oeis.a306;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A306026 Antidiagonal sums of A306024.
 * @author Gregory Morse
 */
public class A306026 extends RowSumSequence {

  /** Construct the sequence. */
  public A306026() {
    super(0, new A306024());
  }
}
