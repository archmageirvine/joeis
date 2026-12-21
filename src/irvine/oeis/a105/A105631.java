package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105631 Row sums of triangle A105629, which is the matrix logarithm of triangle A105623.
 * @author Gregory Morse
 */
public class A105631 extends RowSumSequence {

  /** Construct the sequence. */
  public A105631() {
    super(0, new A105629());
  }
}
