package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105538 Row sums of triangle A105537, which equals the matrix square of triangle A105535.
 * @author Gregory Morse
 */
public class A105538 extends RowSumSequence {

  /** Construct the sequence. */
  public A105538() {
    super(new A105537());
  }
}
