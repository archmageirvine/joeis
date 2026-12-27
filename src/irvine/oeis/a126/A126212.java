package irvine.oeis.a126;

import java.util.BitSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A126212 a(n) = sum of the divisors of n which equal any d(k) for 1&lt;=k&lt;=n, where d(k) is the number of positive divisors of k.
 * @author Gregory Morse
 */
public class A126212 extends Sequence1 {

  private final BitSet mSeen = new BitSet();
  private int mN = 0;

  @Override
  public Z next() {
    final Z[] divs = Jaguar.factor(++mN).divisors();
    mSeen.set(divs.length);
    Z s = Z.ZERO;
    for (final Z d : divs) {
      if (mSeen.get(d.intValueExact())) {
        s = s.add(d);
      }
    }
    return s;
  }
}
