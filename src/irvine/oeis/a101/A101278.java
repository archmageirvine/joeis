package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A101278 Write n in base 3 as n = b_0 + b_1*3 + b_2*3^2 + b_3*3^3 + ...; then a(n) = Product_{i &gt;= 0} prime(i+1)^b_i.
 * @author Sean A. Irvine
 */
public class A101278 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z p = Z.ONE;
    long m = mN;
    Z prod = Z.ONE;
    while (m != 0) {
      p = Functions.NEXT_PRIME.z(p);
      prod = prod.multiply(p.pow(m % 3));
      m /= 3;
    }
    return prod;
  }
}
