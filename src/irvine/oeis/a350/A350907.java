package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.a057.A057277;

/**
 * A350907 Number of unlabeled initially connected digraphs with n arcs.
 * @author Sean A. Irvine
 */
public class A350907 extends A057277 {

  /** Construct the sequence. */
  public A350907() {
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
        return Z.valueOf(700913648767703716L);
      case 24:
        return Z.valueOf(7415270780191604414L);
      case 25:
        return new Z("80316990564932960558");
      default:
        return compute(n);
    }
  }
}
