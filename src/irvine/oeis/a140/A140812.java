package irvine.oeis.a140;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a051.A051717;

/**
 * A140812 a(n) = A051717(2n) + A051717(2n+1).
 * @author Gregory Morse
 */
public class A140812 extends Sequence0 {

  private final Fast mPrime = new Fast();
  private final A051717 mInitial = new A051717();
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN < 2) {
      return mInitial.next().add(mInitial.next());
    }
    // Both Bernoulli twin denominators are den(B(2n)) for n >= 2.
    // By von Staudt-Clausen, den(B(2n)) is the product of p with p - 1 dividing 2n.
    Z result = Z.TWO;
    for (final Z d : Jaguar.factor(Z.valueOf(mN).multiply2()).divisors()) {
      final Z p = d.add(1);
      if (mPrime.isPrime(p)) {
        result = result.multiply(p);
      }
    }
    return result;
  }
}
