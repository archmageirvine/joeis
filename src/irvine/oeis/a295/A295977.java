package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A295977 Number of nonnegative solutions to (x,y) = 1 and x^3 + y^3 &lt;= n.
 * @author Gregory Morse
 */
public class A295977 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    long count = 0;
    for (long x = 0; Z.valueOf(x).pow(3).compareTo(n) <= 0; ++x) {
      final long limit = n.subtract(Z.valueOf(x).pow(3)).root(3).longValueExact();
      for (long y = 0; y <= limit; ++y) {
        if (Functions.GCD.l(x, y) == 1) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
