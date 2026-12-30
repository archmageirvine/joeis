package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A351743 a(1)=1. Thereafter, a(n+1) is the greatest divisor of s(n) which is prime to a(n), where s(n) is the n-th partial sum.
 * @author Gregory Morse
 */
public class A351743 extends Sequence1 {

  private Z mSum = Z.ZERO;
  private Z mPrev = Z.ONE;

  @Override
  public Z next() {
    Z t = mSum.isZero() ? Z.ONE : mSum;
    Z g;
    while (!(g = t.gcd(mPrev)).isOne()) {
      t = t.divide(g);
    }
    mSum = mSum.add(t);
    mPrev = t;
    return t;
  }
}
