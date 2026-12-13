package irvine.oeis.a169;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A169973 a(n) = number of ways to write n as a sum of distinct numbers &lt;= n, where the addition is carryless mod 10.
 * @author Gregory Morse
 */
public class A169973 extends Sequence0 {

  private Map<Z, Z> mCounts = Map.of(Z.ZERO, Z.ONE);
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (!mN.isZero()) {
      final Map<Z, Z> next = new HashMap<>(mCounts);
      for (final Map.Entry<Z, Z> e : mCounts.entrySet()) {
        next.merge(CarrylessDigitArithmetic.add(10, mN, e.getKey()), e.getValue(), Z::add);
      }
      mCounts = next;
    }
    return mCounts.get(mN);
  }
}
