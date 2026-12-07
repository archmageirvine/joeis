package irvine.oeis;

import irvine.math.z.Z;

/**
 * Select a ray or axis from a greedy square spiral.
 * @author Gregory Morse
 */
public class SquareSpiralSpoke extends AbstractSequence {

  private final GreedySquareSpiral mSpiral;
  private final int mDx;
  private final int mDy;
  private final boolean mRay;

  /**
   * Select the cells along a ray or axis in visitation order.
   * @param offset sequence offset
   * @param spiral underlying spiral
   * @param dx horizontal direction
   * @param dy vertical direction
   * @param ray whether to restrict to one side of the origin
   */
  protected SquareSpiralSpoke(final int offset, final GreedySquareSpiral spiral, final int dx, final int dy, final boolean ray) {
    super(offset);
    mSpiral = spiral;
    mDx = dx;
    mDy = dy;
    mRay = ray;
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = mSpiral.next();
      final long x = mSpiral.x();
      final long y = mSpiral.y();
      if (x * mDy == y * mDx && (!mRay || x * mDx >= 0 && y * mDy >= 0)) {
        return value;
      }
    }
  }
}
