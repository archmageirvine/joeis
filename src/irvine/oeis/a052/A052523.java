package irvine.oeis.a052;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A052523 Number of unlabeled mobiles with cycles of length at least 3.
 * @author Sean A. Irvine
 */
public class A052523 extends Sequence0 {

  private final ArrayList<Z> mS = new ArrayList<>();
  private final ArrayList<Z> mLog = new ArrayList<>();

  @Override
  public Z next() {
    final int n = mS.size();
    if (n < 2) {
      final Z value = Z.valueOf(n);
      mS.add(value);
      mLog.add(value);
      return value;
    }
    // L = x*S'/(1-S).  In the cycle transform, the size-one cycles cancel n*s(n).
    Z log = Z.ZERO;
    Z pairs = (n & 1) == 0 ? mS.get(n / 2) : Z.ZERO;
    for (int k = 1; k < n; ++k) {
      log = log.add(mS.get(k).multiply(mLog.get(n - k)));
      pairs = pairs.add(mS.get(k).multiply(mS.get(n - k)));
    }
    Z sum = log;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.equals(Z.ONE)) {
        sum = sum.add(mLog.get(n / d.intValue()).multiply(Functions.PHI.z(d)));
      }
    }
    // Exclude the cycles of length two as well.
    final Z res = sum.divide(n).subtract(pairs.divide2());
    mS.add(res);
    mLog.add(log.add(res.multiply(n)));
    return res;
  }
}
