package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217731 Numbers n such that in Collatz (3x+1) trajectory of n, the number of terms &lt; n equals number of terms &gt; n.
 * @author Gregory Morse
 */
public class A217731 extends Sequence1 {

  private long mN;

  private boolean balanced(final long n) {
    long x = n;
    long balance = 0;
    while (x > 1) {
      if ((x & 1) == 0) {
        x /= 2;
      } else if (x <= (Long.MAX_VALUE - 1) / 3) {
        x = 3 * x + 1;
      } else {
        final Z start = Z.valueOf(n);
        Z y = Z.valueOf(x);
        while (!y.isOne()) {
          y = Functions.COLLATZ.z(y);
          balance += y.compareTo(start);
        }
        break;
      }
      balance += Long.compare(x, n);
    }
    return balance == 0;
  }

  @Override
  public Z next() {
    while (!balanced(++mN)) {
      // Search.
    }
    return Z.valueOf(mN);
  }
}
