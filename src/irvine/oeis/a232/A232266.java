package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.a006.A006456;
import irvine.oeis.triangle.Triangle;

/**
 * A232266 Triangle where T(n,k) = number of compositions of n^2 - k^2 into sums of squares for k=0..n, n&gt;=0, as read by rows.
 * @author Gregory Morse
 */
public class A232266 extends Triangle {
  private final A006456 mCompositions = new A006456();

  @Override
  protected Z compute(final int n, final int k) {
    return mCompositions.a((long) n * n - (long) k * k);
  }
}
