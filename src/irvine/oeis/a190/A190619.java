package irvine.oeis.a190;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A190619 Binary expansions of odd numbers with a single zero in their binary expansion.
 * @author Gregory Morse
 */
public class A190619 extends Sequence1 {

  private int mLength = 2;
  private int mZero = 0;

  @Override
  public Z next() {
    if (mZero == 0) {
      mZero = ++mLength - 2;
    }
    return Z.TEN.pow(mLength).subtract(1).divide(9).subtract(Z.TEN.pow(mZero--));
  }
}
