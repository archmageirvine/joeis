package irvine.oeis.a248;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025528;

/**
 * A248906 Binary representation of prime power divisors of n: Sum_{p^k | n} 2^(A025528(p^k)-1).
 * @author Gregory Morse
 */
public class A248906 extends Sequence1 {

  private final Map<Z, Integer> mIndex = new HashMap<>();
  private final A025528 mCount = new A025528();
  private long mN;

  @Override
  public Z next() {
    final int count = mCount.next().intValueExact();
    if (count > mIndex.size()) {
      mIndex.put(Z.valueOf(mN + 1), count - 1);
    }
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      final Integer bit = mIndex.get(d);
      if (bit != null) {
        res = res.setBit(bit);
      }
    }
    return res;
  }
}
