package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A224824 Smallest m such that Fibonacci(m) &gt;= m^n.
 * @author Gregory Morse
 */
public class A224824 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k = 2;
    while (Functions.FIBONACCI.z(k).compareTo(Z.valueOf(k).pow(mN)) < 0) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
