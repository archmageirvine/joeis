package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a210.A210696;

/**
 * A005500 Number of unrooted triangulations of a quadrilateral with n internal nodes.
 * @author Gregory Morse
 */
public class A005500 extends Sequence0 {

  private final A210696 mRotations = new A210696();
  private final Sequence mReflections;
  private final int mBoundary;
  private final int mInternal;
  private int mN = -1;

  protected A005500(final int boundary, final int internal, final Sequence reflections) {
    mBoundary = boundary;
    mInternal = internal;
    mReflections = reflections;
  }

  /** Construct the sequence. */
  public A005500() {
    this(1, -1, new A005505());
  }

  @Override
  public Z next() {
    ++mN;
    final Z oriented = mRotations.brownG(mInternal < 0 ? mN : mInternal, mBoundary < 0 ? mN : mBoundary);
    return oriented.add(mReflections.next()).divide2();
  }
}
