package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.a014.A014418;

/**
 * A244318 Product of digits+1 of n in Greedy Catalan Base (A014418).
 * @author Georg Fischer
 */
public class A244318 extends A014418 {

  @Override
  public Z a(final Z n) {
    final String gcb = super.a(n).toString();
    Z prod = Z.ONE;
    for (int pos = gcb.length() - 1; pos >= 0; --pos) {
      prod = prod.multiply(gcb.charAt(pos) - '0' + 1);
    }
    return prod;
  }
}
