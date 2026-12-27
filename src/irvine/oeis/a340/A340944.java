package irvine.oeis.a340;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A340944 List of X-coordinates of point moving along one of the arms of a counterclockwise square spiral with four arms; A340945 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A340944 extends Sequence0 {

  private final int mAxis;
  private long mN = -1;

  /**
   * Choose the coordinate of the four-arm spiral.
   * @param axis 0 for x, 1 for y
   */
  protected A340944(final int axis) {
    mAxis = axis;
  }

  /** Construct the sequence. */
  public A340944() {
    this(0);
  }

  @Override
  public Z next() {
    final long t = Functions.SQRT.l(++mN);
    final long s = mN - t * t > t ? t + 1 : t;
    // Rotate (n - s^2, -s) through s quarter turns.
    final long turn = s - mAxis;
    final long v = (turn & 1) == 0 ? mN - s * s : s;
    return Z.valueOf((turn & 2) == 0 ? v : -v);
  }
}
