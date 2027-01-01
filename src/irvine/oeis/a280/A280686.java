package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A280686 Largest Fibonacci proper divisor of n, a(1) = 1.
 * @author Gregory Morse
 */
public class A280686 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN);
    Z best = Z.ONE;
    for (long k = 3; ; ++k) {
      final Z d = Functions.FIBONACCI.z(k);
      if (d.compareTo(x) >= 0) {
        return best;
      }
      if (x.mod(d).isZero()) {
        best = d;
      }
    }
  }
}
