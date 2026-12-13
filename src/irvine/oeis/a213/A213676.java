package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.math.z.Zeckendorf;
import irvine.oeis.Sequence0;

/**
 * A213676 Reversed Zeckendorf binary representation of natural numbers.
 * @author Gregory Morse
 */
public class A213676 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private Z mWord = Z.ZERO;
  private int mPosition = 0;
  private int mLength = 0;

  @Override
  public Z next() {
    if (mPosition == mLength) {
      mN = mN.add(1);
      mWord = Zeckendorf.encode(mN);
      mLength = Math.max(1, mWord.bitLength());
      mPosition = 0;
    }
    return mWord.testBit(mPosition++) ? Z.ONE : Z.ZERO;
  }
}
