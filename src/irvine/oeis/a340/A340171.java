package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A340171 List of X-coordinates of point moving along one of the arms of a counterclockwise double square spiral; A340172 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A340171 extends Sequence0 {

  private final int mAxis;
  private long mValue = 0;
  private long mSide = 0;
  private long mRemaining = 1;

  /**
   * Select the coordinate along the spiral arm.
   * @param axis 0 for x, 1 for y
   */
  protected A340171(final int axis) {
    mAxis = axis;
  }

  /** Construct the sequence. */
  public A340171() {
    this(0);
  }

  @Override
  public Z next() {
    final Z res = Z.valueOf(mValue);
    if ((mSide & 1) == mAxis) {
      mValue += (mSide & 2) == 0 ? 1 : -1;
    }
    if (--mRemaining == 0) {
      mRemaining = ++mSide | 1;
    }
    return res;
  }
}
