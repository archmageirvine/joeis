package irvine.oeis.a367;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A367193 The x-coordinate of the point where x + y = n, x and y are integers and x/y is as close as possible to Pi.
 * @author Gregory Morse
 */
public class A367193 extends Sequence1 {

  private final CR mScale;
  private final CR mTwice;
  private final boolean mY;
  private long mN = 0;

  /**
   * Select the closest ratio and the coordinate.
   * @param target desired ratio
   * @param y return the denominator
   */
  protected A367193(final CR target, final boolean y) {
    mScale = target.add(1).inverse();
    mTwice = target.add(1).multiply(2);
    mY = y;
  }

  /** Construct the sequence. */
  public A367193() {
    this(CR.PI, false);
  }

  @Override
  public Z next() {
    final CR n = CR.valueOf(++mN);
    Z y = mScale.multiply(mN).floor();
    // Compare 1 + target with the midpoint of the two bracketing values of n/y.
    if (y.isZero() || n.divide(y).add(n.divide(y.add(1))).compareTo(mTwice) > 0) {
      y = y.add(1);
    }
    return mY ? y : Z.valueOf(mN).subtract(y);
  }
}
