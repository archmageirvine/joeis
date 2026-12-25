package irvine.oeis.a380;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A380748 Antidiagonal sums of A380747.
 * @author Gregory Morse
 */
public class A380748 extends RowSumSequence {
  /** Construct the sequence. */
  public A380748() {
    super(0, new A380747());
  }
}
