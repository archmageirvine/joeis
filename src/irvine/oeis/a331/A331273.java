package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a072.A072911;

/**
 * A331273 Sum of the iterated exponential totient function (A072911).
 * @author Gregory Morse
 */
public class A331273 extends Sequence1 {

  private final A072911 mPhi = new A072911();
  private long mN = 0;

  @Override
  public Z next() {
    Z k = Z.valueOf(++mN);
    Z sum = Z.ZERO;
    while (!k.isOne()) {
      k = mPhi.a(k);
      sum = sum.add(k);
    }
    return sum;
  }
}
