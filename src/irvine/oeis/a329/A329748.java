package irvine.oeis.a329;

import java.util.BitSet;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A329748 Number of complete compositions of n whose multiplicities cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A329748 extends Sequence0 {

  private int mN = -1;

  private Z count(final int n, final int part, final int length, final BitSet used) {
    if (n == 0) {
      return used.nextClearBit(1) >= used.length() ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int m = 1; m <= n / part; ++m) {
      final boolean seen = used.get(m);
      used.set(m);
      sum = sum.add(count(n - m * part, part + 1, length + m, used).multiply(Binomial.binomial(length + m, m)));
      used.set(m, seen);
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 1, 0, new BitSet());
  }
}
