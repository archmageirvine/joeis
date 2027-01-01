package irvine.oeis.a378;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A378913 a(n) = sum of all positive m such that sigma(m) divides n, where sigma is the sum-of-divisors function (A000203).
 * @author Gregory Morse
 */
public class A378913 extends Sequence1 {

  private final Map<Z, Z> mValues = new HashMap<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    mValues.merge(Functions.SIGMA1.z(mN), mN, Z::add);
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      res = res.add(mValues.getOrDefault(d, Z.ZERO));
    }
    return res;
  }
}
