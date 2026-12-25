package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.TetrationDerivatives;

/**
 * A277538 n-th derivative of the seventh tetration of x (power tower of order 7) x^^7 at x=1.
 * @author Gregory Morse
 */
public class A277538 extends Sequence0 {

  private final TetrationDerivatives mTower = new TetrationDerivatives(7);
  private int mN = -1;

  @Override
  public Z next() {
    return mTower.get(++mN, 7);
  }
}
