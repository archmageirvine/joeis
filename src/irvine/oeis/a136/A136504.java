package irvine.oeis.a136;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A136504 Row sums of triangle A136502.
 * @author Gregory Morse
 */
public class A136504 extends RowSumSequence {

  /** Construct the sequence. */
  public A136504() {
    super(0, new A136502());
  }
}
