package irvine.oeis.a158;

import irvine.math.z.Z;

/**
 * A158264 Table where row n lists the coefficients in the (2^n)-th iteration of x+x^2 for n&gt;=0, read by antidiagonals not including trailing zeros in rows.
 * @author Gregory Morse
 */
public class A158264 extends A158260 {

  private int mRow = -1;
  private int mCol = 0;

  /** Construct the sequence. */
  public A158264() {
    super(0);
  }

  @Override
  protected Z term(final int n) {
    while (true) {
      if (mRow < 0) {
        mRow = mCol;
        mCol = 0;
      }
      final Z c = coeff(++mCol, Z.ONE.shiftLeft(mRow--));
      if (!c.isZero()) {
        return c;
      }
    }
  }
}
