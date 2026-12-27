package irvine.oeis.a083;

import irvine.math.z.Z;

/**
 * A083783 Diagonal of A083782.
 * @author Gregory Morse
 */
public class A083783 extends A083782 {

  private int mN = 0;

  @Override
  public Z next() {
    for (int k = 0; k < mN; ++k) {
      super.next();
    }
    ++mN;
    return super.next();
  }
}
