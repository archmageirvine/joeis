package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.LexicographicSmoothBlockArray;
import irvine.oeis.Sequence1;

/**
 * A184076 Number of (n+1)X5 0..2 arrays with rows and columns in nondecreasing order and with no 2X2 subblock sum differing from a horizontal or vertical neighbor subblock sum by more than one.
 * @author Gregory Morse
 */
public class A184076 extends Sequence1 {

  private final LexicographicSmoothBlockArray mArray;
  private final int mWidth;
  private int mN = 0;

  protected A184076(final int base, final int width) {
    mArray = new LexicographicSmoothBlockArray(base);
    mWidth = width;
  }

  /** Construct the sequence. */
  public A184076() {
    this(3, 5);
  }

  @Override
  public Z next() {
    ++mN;
    return mArray.matrixElement(mN, mWidth == 0 ? mN : mWidth - 1);
  }
}
