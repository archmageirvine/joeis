package irvine.oeis.a166;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A166062 a(n) = denominator(Bernoulli(prime(n) - 1)).
 * @author Gregory Morse
 */
public class A166062 extends Sequence1 {

  private final A000040 mPrimes = new A000040();

  @Override
  public Z next() {
    // Von Staudt-Clausen, including the denominator 2 for B(1).
    Z prod = Z.ONE;
    for (final Z d : Jaguar.factor(mPrimes.next().subtract(1)).divisors()) {
      final Z p = d.add(1);
      if (p.isPrime()) {
        prod = prod.multiply(p);
      }
    }
    return prod;
  }
}
