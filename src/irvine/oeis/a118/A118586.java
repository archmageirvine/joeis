package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A118586 Numbers whose binary expansion contains group of at least two 1's followed by a nonempty group of 0's.
 * @author Gregory Morse
 */
public class A118586 extends Sequence1 {

  private int mWidth = 2;
  private int mZeros = 0;

  @Override
  public Z next() {
    if (mZeros == 0) {
      mZeros = ++mWidth - 2;
    }
    return Z.ONE.shiftLeft(mWidth).subtract(Z.ONE.shiftLeft(mZeros--));
  }
}
