package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005100;

/**
 * A254618 a(n) = k-tuple deficiency of n-th deficient number.
 * @author Gregory Morse
 */
public class A254618 extends A005100 {

  @Override
  public Z next() {
    Z n = super.next();
    long count = 0;
    do {
      ++count;
      n = Functions.SIGMA1.z(n).subtract(n);
    } while (n.signum() > 0 && Functions.SIGMA1.z(n).compareTo(n.multiply2()) < 0);
    return Z.valueOf(count);
  }
}
