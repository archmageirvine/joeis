package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403525 Number of connected labeled Eulerian cactus graphs on 2n+1 vertices in which every cycle has odd length.
 * @author Gregory Morse
 */
public class A403525 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    // Lagrange inversion of the rooted cactus series; successive summands by ratio.
    Q t = Q.HALF;
    Q sum = t;
    for (long k = 1; k < mN; ++k) {
      t = t.multiply(mN - k).multiply(2 * mN + 1).divide(k).divide(2 * (k + 1));
      sum = sum.add(t);
    }
    return sum.multiply(Functions.FACTORIAL.z(2 * mN)).toZ();
  }
}
