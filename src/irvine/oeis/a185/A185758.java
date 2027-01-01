package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185758 A diagonal of triangle A185755.
 * @author Gregory Morse
 */
public class A185758 extends Sequence1 {

  private final A185755 mTriangle = new A185755();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mTriangle.triangleElement(mN + 1, mN - 1);
  }
}
