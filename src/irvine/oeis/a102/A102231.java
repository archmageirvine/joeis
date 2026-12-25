package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A102231 Column 1 of triangle A102230 and equals the convolution of A032349 with A032349 shift right.
 * @author Gregory Morse
 */
public class A102231 extends Sequence0 {
  private final A102230 mTriangle = new A102230();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      mTriangle.next();
    }
    return mTriangle.get(mN, 1);
  }
}
