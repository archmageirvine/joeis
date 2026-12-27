package irvine.oeis.a364;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A364075 Antidiagonal sums of A364074.
 * @author Gregory Morse
 */
public class A364075 extends RowSumSequence {

  /** Construct the sequence. */
  public A364075() {
    super(2, new A364074());
  }
}
