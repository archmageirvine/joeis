package irvine.oeis.a350;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A350228 Multiplicative Van Eck sequence: for n &gt;= 2, if there exists an m &lt; n such that a(m) = a(n), take the largest such m and set a(n+1) = (n-m)*a(n); otherwise a(n+1) = 1. Start with a(1)=1 and a(2)=0.
 * @author Gregory Morse
 */
public class A350228 extends Sequence1 {

  private final Map<Z, Long> mLast = new HashMap<>();
  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z res = mA;
    final Long prev = mLast.put(res, ++mN);
    mA = mN == 1 ? Z.ZERO : prev == null ? Z.ONE : res.multiply(mN - prev);
    return res;
  }
}
