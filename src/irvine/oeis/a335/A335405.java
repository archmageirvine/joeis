package irvine.oeis.a335;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A335405 Number of integer compositions of n with product n.
 * @author Gregory Morse
 */
public class A335405 extends Sequence0 {

  private int mN = -1;

  private Z count(final int product, final int sum, final int length) {
    if (product == 1) {
      // Insert the remaining ones among the ordered factors.
      return Binomial.binomial(sum + length, length);
    }
    Z res = Z.ZERO;
    for (final Z d : Jaguar.factor(product).divisors()) {
      final int k = d.intValueExact();
      if (k > 1) {
        res = res.add(count(product / k, sum - k, length + 1));
      }
    }
    return res;
  }

  @Override
  public Z next() {
    return ++mN == 0 ? Z.ZERO : count(mN, mN, 0);
  }
}
