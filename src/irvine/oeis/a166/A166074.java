package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A166074 a(n) = n^2 - [largest Fibonacci number &lt;= n^2].
 * @author Gregory Morse
 */
public class A166074 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN).square();
    while (mB.compareTo(x) < 0) {
      final Z t = mA.add(mB);
      mA = mB;
      mB = t;
    }
    return mB.equals(x) ? Z.ZERO : x.subtract(mA);
  }
}
