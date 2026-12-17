package irvine.oeis.a300;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A300893 L.g.f.: log(Product_{k&gt;=1} (1 + x^k)/(1 + x^prime(k))) = Sum_{n&gt;=1} a(n)*x^n/n.
 * @author Gregory Morse
 */
public class A300893 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private long mN = 0;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (!mPrime.isPrime(d)) {
        sum = ((mN / d.longValue()) & 1) == 1 ? sum.add(d) : sum.subtract(d);
      }
    }
    return sum;
  }
}
