package irvine.oeis.a157;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A157046 Maximum number of partitions of n into exactly k parts, each &lt;= k. a(n) is maximum in each row of A157044.
 * @author Gregory Morse
 */
public class A157046 extends Sequence0 {

  private final A157044 mTriangle = new A157044();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    Z max = Z.ONE;
    for (int k = 1; k <= mN; ++k) {
      max = max.max(mTriangle.next());
    }
    return max;
  }
}
