package irvine.oeis.a104;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A104648 Cardinality of set of sets of parts of all partitions of n into odd parts.
 * @author Gregory Morse
 */
public class A104648 extends Sequence0 {

  private int mN = -1;

  // Choose each odd part once, tracking sums available from extra copies.
  private Z count(final int n, final int min, final BigInteger extra) {
    Z sum = extra.testBit(n) ? Z.ONE : Z.ZERO;
    for (int k = min; k <= n; k += 2) {
      BigInteger more = extra;
      for (int j = k; j <= n - k; j *= 2) {
        more = more.or(more.shiftLeft(j));
      }
      sum = sum.add(count(n - k, k + 2, more));
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 1, BigInteger.ONE);
  }
}
