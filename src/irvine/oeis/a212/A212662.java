package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.a099.A099304;

/**
 * A212662 Numbers k for which k' = x' + y', where x &gt; 0, k = x + y, and k', x', y' are the arithmetic derivatives of k, x, y.
 * @author Gregory Morse
 */
public class A212662 extends A099304 {

  private int mN = 0;

  @Override
  public Z next() {
    while (true) {
      final long d = derivative(++mN);
      for (int k = 1; k <= mN / 2; ++k) {
        if (derivative(k) + derivative(mN - k) == d) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
