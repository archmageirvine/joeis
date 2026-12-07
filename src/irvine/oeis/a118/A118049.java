package irvine.oeis.a118;

import irvine.oeis.triangle.RowSumSequence;
import irvine.oeis.triangle.UpwardShiftProductTriangle;

/**
 * A118049 Row sums of triangle A118045; also equals a bisection of A118037, which is the antidiagonal sums of triangle A118032.
 * triangle A118032.
 * @author Gregory Morse
 */
public class A118049 extends RowSumSequence {

  /** Construct the sequence. */
  public A118049() {
    super(new UpwardShiftProductTriangle(new A118032()));
  }
}
