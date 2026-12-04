package irvine.oeis.a118;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A118044 Row sums of triangle A118040, which is the matrix square of triangle A118032; also equals a bisection of A118037, which is the antidiagonal sums of A118032.
 * A118037, which is the antidiagonal sums of A118032.
 * @author Gregory Morse
 */
public class A118044 extends RowSumSequence {

  /** Construct the sequence. */
  public A118044() {
    super(new A118040());
  }
}
