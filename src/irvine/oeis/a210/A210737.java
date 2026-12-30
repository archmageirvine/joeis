package irvine.oeis.a210;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A210737 Number of Dyck n-paths all of whose ascents have prime lengths.
 * @author Gregory Morse
 */
public class A210737 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private int mN = -1;

  @Override
  public Z next() {
    // Lagrange inversion: extract [x^n] (1 + sum_p x^p)^(n+1) by logarithmic differentiation.
    final Z[] c = new Z[++mN + 1];
    c[0] = Z.ONE;
    for (int j = 1; j <= mN; ++j) {
      Z sum = Z.ZERO;
      for (long p = 2; p <= j; p = mPrime.nextPrime(p)) {
        sum = sum.add(c[j - (int) p].multiply(p * (mN + 2) - j));
      }
      c[j] = sum.divide(j);
    }
    return c[mN].divide(mN + 1);
  }
}
