package irvine.oeis.a244;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A244670 Product of divisors of n / sum of divisors of n for n such that product of divisors of n is divisible by sum of divisors of n.
 * @author Gregory Morse
 */
public class A244670 extends Sequence1 {

  private long mN;

  @Override
  public Z next() {
    while (true) {
      Z product = Z.ONE;
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(++mN).divisors()) {
        product = product.multiply(d);
        sum = sum.add(d);
      }
      final Z[] qr = product.divideAndRemainder(sum);
      if (qr[1].isZero()) {
        return qr[0];
      }
    }
  }
}
