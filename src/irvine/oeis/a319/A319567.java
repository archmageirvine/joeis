package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A319567 Product of y divided by the GCD of y to the power of the length of y, where y is the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A319567 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }
    final FactorSequence fs = Jaguar.factor(mN);
    Z prod = Z.ONE;
    Z gcd = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      final Z part = Functions.PRIME_PI.z(p);
      prod = prod.multiply(part.pow(fs.getExponent(p)));
      gcd = gcd.gcd(part);
    }
    return prod.divide(gcd.pow(fs.bigOmega()));
  }
}
