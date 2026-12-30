package irvine.oeis.a301;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a001.A001055;

/**
 * A301829 Number of ways to choose a nonempty submultiset of a factorization of n into factors greater than one.
 * @author Gregory Morse
 */
public class A301829 extends A001055 {

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!d.isOne()) {
        sum = sum.add(super.a(d.longValueExact()).multiply(super.a(n / d.longValueExact())));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
