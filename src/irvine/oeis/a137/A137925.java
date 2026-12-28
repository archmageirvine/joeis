package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a002.A002808;

/**
 * A137925 a(n) = the largest divisor of n that is coprime to A002808(n). (A002808(n) = the n-th composite.).
 * @author Gregory Morse
 */
public class A137925 extends Sequence1 {

  private final A002808 mSeq = new A002808();
  private long mN = 0;

  @Override
  public Z next() {
    final Z c = mSeq.next();
    Z t = Z.valueOf(++mN);
    for (Z g = t.gcd(c); !Z.ONE.equals(g); g = t.gcd(c)) {
      t = t.divide(g);
    }
    return t;
  }
}
