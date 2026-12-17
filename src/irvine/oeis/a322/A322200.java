package irvine.oeis.a322;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A322200 L.g.f.: L(x,y) = log( Product_{n&gt;=1} 1/(1 - (x^n + y^n)) ), where L(x,y) = Sum_{n&gt;=0} Sum_{k&gt;=0} T(n,k) * x^n*y^k / (n+k) such that L(0,0) = 0, as a symmetric square table of coefficients T(n,k) read by antidiagonals starting with T(0,0) = 0.
 * @author Gregory Morse
 */
public class A322200 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    if (mN == 0) {
      return Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(Functions.GCD.i(mN, mK)).divisors()) {
      final int j = d.intValue();
      sum = sum.add(Binomial.binomial(mN / j, mK / j).multiply(d));
    }
    return sum;
  }
}
