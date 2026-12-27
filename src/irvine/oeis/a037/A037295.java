package irvine.oeis.a037;

import irvine.math.z.Z;
import irvine.oeis.a000.A000219;
import irvine.oeis.transform.EulerTransform;

/**
 * A037295 Number of (s,3) gates.
 * @author Gregory Morse
 */
public class A037295 extends EulerTransform {

  // After Andrew Howroyd
  private final A000219 mPlanes = new A000219();
  private Z mSum = mPlanes.next();
  private Z mDoubleSum = mSum;
  private Z mPrev = Z.ZERO;

  /** Construct the sequence. */
  public A037295() {
    super(1);
  }

  @Override
  protected Z advance() {
    mSum = mSum.add(mPlanes.next());
    mDoubleSum = mDoubleSum.add(mSum);
    final Z tri = Z.valueOf(mN + 1L).multiply(mN + 2L).divide2();
    final Z t = mDoubleSum.subtract(tri).multiply(mN);
    final Z q = t.subtract(mPrev).add(tri).add(mN == 1 ? 1 : -1);
    mPrev = t;
    return q;
  }

  @Override
  public Z next() {
    return super.next().subtract(1);
  }
}
