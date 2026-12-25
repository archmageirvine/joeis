package irvine.oeis.a373;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A373342 Antidiagonal sums of A373341.
 * @author Gregory Morse
 */
public class A373342 extends RowSumSequence {

  /** Construct the sequence. */
  public A373342() {
    super(1, new A373341());
  }
}
