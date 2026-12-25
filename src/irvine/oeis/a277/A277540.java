package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.TetrationDerivatives;

/**
 * A277540 n-th derivative of the ninth tetration of x (power tower of order 9) x^^9 at x=1.
 * @author Gregory Morse
 */
public class A277540 extends Sequence0 {

  private final TetrationDerivatives mTower = new TetrationDerivatives(9);
  private int mN = -1;

  @Override
  public Z next() {
    return mTower.get(++mN, 9);
  }
}
