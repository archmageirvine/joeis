package irvine.oeis.a334;

import java.awt.Point;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A334233 a(n) is the X-coordinate of the point at n steps forward from the origin along the H-order curve defined in A334232; sequence A334234 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334233 extends Sequence0 {

  private static final int[] DX = {1, 0, -1, 0};
  private static final int[] DY = {0, 1, 0, -1};
  private final boolean mVertical;
  private final boolean mBackward;
  private final Point mPoint = new Point();

  /**
   * Select the traversal and coordinate.
   * @param vertical return the ordinate
   * @param backward traverse backwards
   */
  protected A334233(final boolean vertical, final boolean backward) {
    mVertical = vertical;
    mBackward = backward;
  }

  /** Construct the sequence. */
  public A334233() {
    this(false, false);
  }

  private static boolean center(final int x, final int y) {
    return x > 0 && y > 0 && Integer.lowestOneBit(x) == Integer.lowestOneBit(y);
  }

  private static int direction(final int x, final int y) {
    // Each doubling joins four smaller cycles by changing four edges near the center.
    if ((x & 1) == 0) {
      if ((y & 1) != 0 || center(x + 2, y)) {
        return 3;
      }
      return center(x, y) ? 2 : 0;
    }
    if ((y & 1) == 0 || center(x - 1, y + 1)) {
      return 1;
    }
    return center(x + 1, y + 1) ? 0 : 2;
  }

  static void step(final Point p, final boolean backward) {
    if (!backward) {
      final int d = direction(p.x, p.y);
      p.translate(DX[d], DY[d]);
      return;
    }
    for (int d = 0; d < 4; ++d) {
      final int x = p.x - DX[d];
      final int y = p.y - DY[d];
      if (x >= 0 && y >= 0 && direction(x, y) == d) {
        p.setLocation(x, y);
        return;
      }
    }
    throw new IllegalStateException();
  }

  @Override
  public Z next() {
    final Z res = Z.valueOf(mVertical ? mPoint.y : mPoint.x);
    step(mPoint, mBackward);
    return res;
  }
}
