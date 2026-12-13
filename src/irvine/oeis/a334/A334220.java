package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.UCurve;
import irvine.util.Pair;

/**
 * A334220 a(n) is the X-coordinate of the point at n steps forward from the origin along the space filling curve U defined in A334188; sequence A334221 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334220 extends Sequence0 {

  private final UCurve mCurve;
  private final boolean mVertical;

  /** Construct the sequence. */
  public A334220() {
    this(false, false);
  }

  /**
   * Select the direction and coordinate of U.
   * @param backward whether to take backward steps
   * @param vertical whether to return the vertical coordinate
   */
  protected A334220(final boolean backward, final boolean vertical) {
    mCurve = new UCurve(backward);
    mVertical = vertical;
  }

  @Override
  public Z next() {
    final Pair<Long, Long> point = mCurve.point();
    mCurve.move();
    return Z.valueOf(mVertical ? point.right() : point.left());
  }
}
