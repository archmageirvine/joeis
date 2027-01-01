package irvine.oeis.a378;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378637 Largest m &lt;= n such that phi(m) divides n, where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A378637 extends Sequence1 {

  private final Map<Z, Z> mValues = new HashMap<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    mValues.merge(Functions.PHI.z(mN), mN, Z::max);
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      res = res.max(mValues.getOrDefault(d, Z.ZERO));
    }
    return res;
  }
}
