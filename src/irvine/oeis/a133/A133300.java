package irvine.oeis.a133;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A133300 Square array read along upward antidiagonals. S(n,m) is the number of domino tilings of an n-row and m-column checkerboard with a black upper-left square, where any vertical dominoes are allowed and horizontal dominoes must be placed so that the black square is on the left.
 * @author Gregory Morse
 */
public class A133300 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A133300() {
    super(1, 1, 1, 1);
  }

  @Override
  public Z matrixElement(final int m, final int n) {
    return (m & 1) == 0 ? Z.ONE : (n & 1) == 1 ? Z.ZERO : Z.valueOf((m + 1) / 2).pow(n / 2);
  }
}
