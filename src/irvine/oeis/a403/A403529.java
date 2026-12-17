package irvine.oeis.a403;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403529 a(n) is the least number such that x has maximum order modulo n if and only if x has maximum order modulo a(n).
 * @author Gregory Morse
 */
public class A403529 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    final Z[] primes = fs.toZArray();
    Z product = Z.ONE;
    for (final Z p : primes) {
      final int e = fs.getExponent(p);
      int f = 0;
      for (final Z q : primes) {
        f = Math.max(f, Functions.VALUATION.i(q.subtract(1), p));
      }
      final int exponent;
      if (Z.TWO.equals(p)) {
        exponent = f < 2 ? Math.min(e, 4) : e <= f + 1 ? 1 : Math.min(e, f + 3);
      } else {
        exponent = e <= f ? 1 : Math.min(e, f + 2);
      }
      product = product.multiply(p.pow(exponent));
    }
    return product;
  }
}
