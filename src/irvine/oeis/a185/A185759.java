package irvine.oeis.a185;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A185759 A diagonal of triangle A185755.
 * @author Gregory Morse
 */
public class A185759 extends Sequence1 {

  private final A185755 mTriangle = new A185755();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    return mTriangle.triangleElement(mN + 2, mN - 1);
  }
}
