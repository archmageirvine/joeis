package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A309537 Total number of Fibonacci parts in all compositions of n.
 * @author Gregory Morse
 */
public class A309537 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (long k = 2; ; ++k) {
      final long d = mN - Functions.FIBONACCI.l(k);
      if (d < 0) {
        return sum;
      }
      // Mark a part between two arbitrary compositions.
      sum = sum.add(d == 0 ? Z.ONE : Z.valueOf(d + 3).shiftLeft(d - 2));
    }
  }
}
