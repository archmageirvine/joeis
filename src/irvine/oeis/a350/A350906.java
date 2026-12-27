package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.a057.A057278;

/**
 * A350906 Number of unlabeled initially-finally connected digraphs with n arcs.
 * @author Sean A. Irvine
 */
public class A350906 extends A057278 {

  /** Construct the sequence. */
  public A350906() {
    super(0);
  }

  private int mN = 0;

  /**
   * Count directly, bypassing cached values.
   * @param n number of arcs
   * @return the number of digraphs
   */
  public Z compute(final int n) {
    Z sum = Z.ZERO;
    for (int k = 1; k <= n + 1; ++k) {
      sum = sum.add(gfRow(k, n).coeff(n).toZ());
    }
    return sum;
  }

  @Override
  public Z next() {
    final int n = mN++;
    // Cache the slow terms obtained with compute.
    switch (n) {
      case 23:
        return Z.valueOf(127351374611721837L);
      case 24:
        return Z.valueOf(1290198076415425548L);
      case 25:
        return new Z("13390893744153374776");
      default:
        return compute(n);
    }
  }
}
