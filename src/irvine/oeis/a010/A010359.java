package irvine.oeis.a010;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A010359 Number of rooted multi-edge stars with n edges.
 * @author Gregory Morse
 */
public class A010359 extends Sequence1 {

  private final A010360 mTriangle = new A010360();
  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int k = 2; k <= mN; ++k) {
      sum = sum.add(mTriangle.next());
    }
    return sum;
  }
}
