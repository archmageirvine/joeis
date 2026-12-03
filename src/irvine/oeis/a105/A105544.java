package irvine.oeis.a105;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A105544 Row sums of triangle A105542, which equals the matrix square of triangle A105540.
 * @author Gregory Morse
 */
public class A105544 extends RowSumSequence {

  /** Construct the sequence. */
  public A105544() {
    super(new A105542());
  }
}
