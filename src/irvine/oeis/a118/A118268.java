package irvine.oeis.a118;

import irvine.math.z.Z;

/**
 * A118268 a(0)= A118269(0) = 1. Place A118269(n) written in binary to end of sequence A118268 (with each binary digit entered separately and where '0' is appended to sequence if A118269(n) = 0). A118269(n) is number of times n written in binary occurs among the earlier terms (before A118269(n) in binary is added) of this sequence concatenated.
 * @author Gregory Morse
 */
public class A118268 extends A118269 {

  private int mPos = 0;

  @Override
  public Z next() {
    if (mPos == mDigits.length()) {
      super.next();
    }
    return Z.valueOf(mDigits.charAt(mPos++) - '0');
  }
}
