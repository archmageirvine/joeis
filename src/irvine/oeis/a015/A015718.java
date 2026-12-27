package irvine.oeis.a015;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a000.A000009;

/**
 * A015718 Triangular array T given by rows: T(n,k) = number of partitions of n into distinct parts, none of which is k (1&lt;=k&lt;=n).
 * @author Sean A. Irvine
 */
public class A015718 extends A000009 {

  private long mN = 0;

  {
    setOffset(1);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    final long row = Functions.TRINV.l(n - 1) + 1;
    final long k = n - Functions.TRIANGULAR.l(row - 1);
    // Divide the distinct-part generating function by 1 + x^k.
    Z sum = Z.ZERO;
    for (long j = row % k; j <= row; j += k) {
      sum = super.a(j).subtract(sum);
    }
    return sum;
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
