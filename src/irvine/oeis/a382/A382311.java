package irvine.oeis.a382;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A382311 Antidiagonal sums of A382310.
 * @author Gregory Morse
 */
public class A382311 extends RowSumSequence {

  /** Construct the sequence. */
  public A382311() {
    super(0, new A382310());
  }
}
