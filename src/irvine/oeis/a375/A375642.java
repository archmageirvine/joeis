package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A375642 a(n) is the number of i for which n - Fibonacci(i) is prime.
 * @author Gregory Morse
 */
public class A375642 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    long cnt = 0;
    for (long k = 0; ; ++k) {
      final Z d = n.subtract(Functions.FIBONACCI.z(k));
      if (d.compareTo(Z.TWO) < 0) {
        return Z.valueOf(cnt);
      }
      if (d.isProbablePrime()) {
        ++cnt;
      }
    }
  }
}
