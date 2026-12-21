package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105625 Row sums of triangle A105623.
 * @author Gregory Morse
 */
public class A105625 extends RowSumSequence {

  /** Construct the sequence. */
  public A105625() {
    super(0, new A105623());
  }
}
