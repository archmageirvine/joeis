package irvine.oeis.a199;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A199582 Central terms of the triangle in A199333: a(n) = A199333(n,[n/2]).
 * @author Gregory Morse
 */
public class A199582 extends Sequence0 {

  private final A199333 mTriangle = new A199333();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      mTriangle.next();
    }
    return mTriangle.get(mN, mN / 2);
  }
}
