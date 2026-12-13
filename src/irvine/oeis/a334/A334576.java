package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a020.A020986;

/**
 * A334576 a(n) is the X-coordinate of the n-th point of the space filling curve P defined in Comments section; sequence A334577 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334576 extends Sequence0 {

  private final Sequence mCoordinate;
  private Z mPrevious = null;

  /** Construct the sequence. */
  public A334576() {
    this(new A020986());
  }

  /**
   * Take the midpoints of the given coordinate stream.
   * @param coordinate underlying coordinate stream
   */
  protected A334576(final Sequence coordinate) {
    mCoordinate = coordinate;
  }

  @Override
  public Z next() {
    final Z next = mCoordinate.next();
    final Z res = mPrevious == null ? Z.ZERO : mPrevious.add(next).subtract(1).divide2();
    mPrevious = next;
    return res;
  }
}
