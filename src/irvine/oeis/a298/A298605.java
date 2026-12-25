package irvine.oeis.a298;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.TetrationDerivatives;
import irvine.oeis.triangle.Triangle;

/**
 * A298605 T(n,k) is 1/(k-1)! times the n-th derivative of the difference between the k-th tetration of x (power tower of order k) and its predecessor at x=1; triangle T(n,k), n&gt;=1, 1&lt;=k&lt;=n, read by rows.
 * @author Gregory Morse
 */
public class A298605 extends Triangle {

  private final TetrationDerivatives mTower = new TetrationDerivatives(Integer.MAX_VALUE);

  /** Construct the sequence. */
  public A298605() {
    super(1);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return mTower.get(n + 1, k + 1).subtract(mTower.get(n + 1, k)).divide(Functions.FACTORIAL.z(k));
  }
}
