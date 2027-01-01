package irvine.oeis.a130;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a006.A006882;

/**
 * A130479 a(n) = smallest positive integer such that lcm(a(0),a(1),a(2),..,a(n)) is a multiple of n!!, for all nonnegative integers n. (n!! = n(n-2)(n-4)...(2 or 1).).
 * @author Gregory Morse
 */
public class A130479 extends Sequence0 {

  private final A006882 mDoubleFactorial = new A006882();
  /** Running least common multiple. */
  protected Z mLcm = Z.ONE;

  @Override
  public Z next() {
    final Z target = mDoubleFactorial.next();
    // Supply the entire prime power whenever the previous lcm falls short.
    Z res = Z.ONE;
    for (final Z p : Jaguar.factor(target.divide(target.gcd(mLcm))).toZArray()) {
      Z t = target;
      while (t.mod(p).isZero()) {
        res = res.multiply(p);
        t = t.divide(p);
      }
    }
    mLcm = mLcm.lcm(res);
    return res;
  }
}
