package irvine.oeis.a332;

import irvine.oeis.GridCurve;
import irvine.oeis.Sequence;
import irvine.oeis.a014.A014577;

/**
 * A332383 a(n) is the X-coordinate of the n-th point of the dragon curve. Sequence A332384 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A332383 extends GridCurve {

  /** Construct the sequence. */
  public A332383() {
    this(false);
  }

  /**
   * Select the coordinate of the curve.
   * @param y whether to return the vertical coordinate
   */
  protected A332383(final boolean y) {
    super(y);
  }

  private final Sequence mFolds = new A014577();
  private int mDirection = 0;

  @Override
  protected int direction(final long n) {
    final int res = mDirection;
    mDirection = (mDirection + (mFolds.next().isOne() ? 1 : 3)) & 3;
    return res;
  }
}
