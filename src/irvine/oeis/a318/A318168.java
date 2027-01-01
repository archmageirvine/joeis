package irvine.oeis.a318;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.a005.A005101;

/**
 * A318168 Reverse Erd\u0151s-Nicolas numbers: abundant numbers m such that the sum of the last k proper divisors of m is equal to m for some k.
 * @author Gregory Morse
 */
public class A318168 extends A005101 {

  @Override
  public Z next() {
    while (true) {
      final Z n = super.next();
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z rem = n;
      for (int i = d.length - 2; i >= 0 && rem.signum() > 0; --i) {
        rem = rem.subtract(d[i]);
      }
      if (rem.isZero()) {
        return n;
      }
    }
  }
}
