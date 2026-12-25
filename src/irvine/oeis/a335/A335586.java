package irvine.oeis.a335;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a341.A341478;
import irvine.oeis.a341.A341479;

/**
 * A335586 Number of domino tilings of a 2n X 2n toroidal grid.
 * @author Gregory Morse
 */
public class A335586 extends Sequence0 {

  private final A341478 mCylinder = new A341478();
  private final A341479 mTwist = new A341479();

  private int mN = -1;

  @Override
  public Z next() {
    final int n = ++mN;
    return n == 0 ? Z.ONE : mCylinder.a(n).square().multiply(4).add(mTwist.a(n).divide2());
  }
}
