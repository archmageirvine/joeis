package irvine.oeis.a341;

import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A341679 a(1) = 1; for n &gt; 1, a(n) = n divided by the most recently appearing divisor of n in all previous terms.
 * @author Gregory Morse
 */
public class A341679 extends Sequence1 {

  private final HashMap<Z, Long> mLast = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    Z best = Z.ONE;
    long pos = 0;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      final long k = mLast.getOrDefault(d, 0L);
      if (k > pos) {
        best = d;
        pos = k;
      }
    }
    final Z res = Z.valueOf(mN).divide(best);
    mLast.put(res, mN);
    return res;
  }
}
