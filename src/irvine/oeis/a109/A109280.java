package irvine.oeis.a109;

import irvine.factor.util.FactorUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A109280 Numbers n such that z(n) and z(n+1) are both prime, where z(n) = a^d + b^d + c^d + ..., where a*b*c* ... is the prime factorization of n and d is the largest digit of n.
 * @author Gregory Morse
 */
public class A109280 extends Sequence1 {

  private long mN = 0;
  private boolean mPrime = false;

  @Override
  public Z next() {
    while (true) {
      final boolean prev = mPrime;
      final long d = Functions.DIGIT_MAX.l(++mN);
      mPrime = FactorUtils.iterate(mN, Z.ZERO, (s, p, e) -> s.add(p.pow(d).multiply(e))).isProbablePrime();
      if (prev && mPrime) {
        return Z.valueOf(mN - 1);
      }
    }
  }
}
