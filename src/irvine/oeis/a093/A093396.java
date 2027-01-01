package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a091.A091507;

/**
 * A093396 Denominators of n divided by the product of the anti-divisors of n.
 * @author Gregory Morse
 */
public class A093396 extends A091507 {

  private long mN = 2;

  @Override
  public Z next() {
    final Z product = super.next();
    return product.divide(product.gcd(Z.valueOf(++mN)));
  }
}
