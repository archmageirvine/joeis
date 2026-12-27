package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a274.A274820;

/**
 * Colors on a spoke of the triangular-net spiral A274820.
 * @author Gregory Morse
 */
public class HexSpiralSpoke extends Sequence0 {

  private final Sequence mSpiral = new A274820();
  private final int mSide;
  private long mRadius = -1;
  private long mIndex = -1;

  /**
   * Select the spoke.
   * @param side 1 for angle zero, 2 for 60 degrees, and so on through 6
   */
  protected HexSpiralSpoke(final int side) {
    mSide = side;
  }

  @Override
  public Z next() {
    ++mRadius;
    // Shell r starts after 3*r*(r-1) cells and each side has r cells.
    final long target = Math.multiplyExact(mRadius, Math.addExact(Math.multiplyExact(3, mRadius - 1), mSide));
    Z value;
    do {
      value = mSpiral.next();
    } while (++mIndex < target);
    return value;
  }
}
