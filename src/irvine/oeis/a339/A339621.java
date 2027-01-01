package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A339621 Sum of Fibonacci divisors of n^2 + 1.
 * @author Gregory Morse
 */
public class A339621 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN).square().add(1);
    Z sum = Z.ONE;
    for (long k = 3; ; ++k) {
      final Z d = Functions.FIBONACCI.z(k);
      if (d.compareTo(x) > 0) {
        return sum;
      }
      if (x.mod(d).isZero()) {
        sum = sum.add(d);
      }
    }
  }
}
