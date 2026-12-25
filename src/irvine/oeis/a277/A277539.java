package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.TetrationDerivatives;

/**
 * A277539 n-th derivative of the eighth tetration of x (power tower of order 8) x^^8 at x=1.
 * @author Gregory Morse
 */
public class A277539 extends Sequence0 {

  private final TetrationDerivatives mTower = new TetrationDerivatives(8);
  private int mN = -1;

  @Override
  public Z next() {
    return mTower.get(++mN, 8);
  }
}
