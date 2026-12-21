package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A218020 Shifts 3 places left under Euler transform with a(0)=0 and a(n)=1 for n &lt; 3.
 * @author Gregory Morse
 */
public class A218020 extends EulerTransform {

  private final int mShift;

  protected A218020(final int shift) {
    super(0);
    mShift = shift;
  }

  /** Construct the sequence. */
  public A218020() {
    this(3);
  }

  private int mIndex = -1;

  @Override
  protected Z advance() {
    return mN <= mShift ? Z.ONE : mBs.get(mN - mShift);
  }

  @Override
  public Z next() {
    if (++mIndex == 0) {
      return Z.ZERO;
    }
    return mIndex <= mShift ? Z.ONE : super.next();
  }
}
