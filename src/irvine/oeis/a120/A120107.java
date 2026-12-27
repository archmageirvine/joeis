package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A120107 a(n) = Sum_{k=0..floor(n/2)} lcm(1,...,2*(n-k)+2)/lcm(1,...,2*k+2).
 * @author Gregory Morse
 */
public class A120107 extends Sequence0 {

  private final A120105 mTriangle = new A120105();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int k = 0; k <= mN / 2; ++k) {
      sum = sum.add(mTriangle.triangleElement(mN - k, k));
    }
    return sum;
  }
}
