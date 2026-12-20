package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.a004.A004111;

/**
 * A000220 Number of asymmetric trees with n nodes (also called identity trees).
 * @author Sean A. Irvine
 */
public class A000220 extends A004111 {

  private int mN = 0;

  /** Construct the sequence. */
  public A000220() {
    setOffset(1);
    super.next();
  }

  @Override
  public Z next() {
    Z a = super.next().multiply2();
    final int n = ++mN;
    if ((n & 1) == 0) {
      a = a.subtract(a(n / 2));
    }
    for (int k = 1; k < n; ++k) {
      a = a.subtract(a(k).multiply(a(n - k)));
    }
    return a.divide2();
  }
}
