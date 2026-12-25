package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.TetrationDerivatives;

/**
 * A277541 n-th derivative of the tenth tetration of x (power tower of order 10) x^^10 at x=1.
 * @author Gregory Morse
 */
public class A277541 extends Sequence0 {

  private final TetrationDerivatives mTower = new TetrationDerivatives(10);
  private int mN = -1;

  @Override
  public Z next() {
    return mTower.get(++mN, 10);
  }
}
