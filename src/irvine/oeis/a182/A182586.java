package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a004.A004481;

/**
 * A182586 a(n) is the unique nonnegative integer m such that the Grundy function of the position [n,m] for the Wythoff game evaluates to 1.
 * @author Gregory Morse
 */
public class A182586 extends Sequence1 {

  private final A004481 mGame = new A004481();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    Z k = Z.ZERO;
    while (!mGame.wytQueens(mN, k).isOne()) {
      k = k.add(1);
    }
    return k;
  }
}
