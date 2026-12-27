package irvine.oeis.a294;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a101.A101296;

/**
 * A294897 a(n) = Product_{d|n, gcd(d,n/d)&gt;1} prime(A101296(gcd(d,n/d))-1).
 * @author Gregory Morse
 */
public class A294897 extends Sequence1 {

  private final DirectSequence mSignature = DirectSequence.create(new A101296());
  private long mN = 0;

  @Override
  public Z next() {
    Z product = Z.ONE;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      final long g = Functions.GCD.l(d.longValue(), mN / d.longValue());
      if (g > 1) {
        product = product.multiply(Functions.PRIME.z(mSignature.a(g).intValueExact() - 1));
      }
    }
    return product;
  }
}
