package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a059.A059252;
import irvine.oeis.a059.A059253;

/**
 * A341018 a(n) is the X-coordinate of the n-th point of the space filling curve M defined in Comments section; A341019 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A341018 extends Sequence0 {

  private final Sequence mHilbertX = new A059253();
  private final Sequence mHilbertY = new A059252();
  private final boolean mYCoordinate;
  private Z mX = Z.ZERO;
  private Z mY = Z.ZERO;
  private Z mCenter = Z.ZERO;
  private boolean mOdd = false;

  /** Construct the sequence. */
  public A341018() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param y whether to return the vertical coordinate
   */
  protected A341018(final boolean y) {
    mYCoordinate = y;
  }

  @Override
  public Z next() {
    mOdd = !mOdd;
    if (!mOdd) {
      mCenter = mX.add(mY).add(1);
      return (mYCoordinate ? mY : mX).multiply2().add(1);
    }
    // Even points keep the previous odd sum and the following odd difference.
    mX = mHilbertX.next();
    mY = mHilbertY.next();
    return mYCoordinate ? mCenter.add(mY).subtract(mX) : mCenter.add(mX).subtract(mY);
  }
}
