package irvine.oeis.a100;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A100346 Number of compositions of n into divisors of n.
 * @author Gregory Morse
 */
public class A100346 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final Z[] divisors = Jaguar.factor(mN).divisors();
    final Z[] ways = new Z[mN + 1];
    ways[0] = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      Z sum = Z.ZERO;
      for (final Z d : divisors) {
        if (d.intValueExact() <= k) {
          sum = sum.add(ways[k - d.intValueExact()]);
        }
      }
      ways[k] = sum;
    }
    return ways[mN];
  }
}
