package irvine.oeis.a117;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A117419 Column 1 of triangle A117418; also row sums of triangle A117418; also column 0 of the matrix square of triangle A117418.
 * triangle A117418.
 * @author Gregory Morse
 */
public class A117419 extends RowSumSequence {

  /** Construct the sequence. */
  public A117419() {
    super(new A117418());
  }
}
