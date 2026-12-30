package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A368511 Number of ordered partitions of an n-set into blocks of size &lt;= sqrt(n).
 * @author Gregory Morse
 */
public class A368511 extends Sequence0 {

  private int mN = -1;

  protected int limit(final int n) {
    return Functions.SQRT.i(n);
  }

  @Override
  public Z next() {
    final int max = limit(++mN);
    final Z[] counts = new Z[mN + 1];
    counts[0] = Z.ONE;
    for (int j = 1; j <= mN; ++j) {
      Z sum = Z.ZERO;
      Z choose = Z.ONE;
      for (int k = 1; k <= Math.min(j, max); ++k) {
        choose = choose.multiply(j + 1 - k).divide(k);
        sum = sum.add(choose.multiply(counts[j - k]));
      }
      counts[j] = sum;
    }
    return counts[mN];
  }
}
