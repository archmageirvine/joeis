package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A124836 Central terms of even-indexed rows in triangle A124834.
 * @author Gregory Morse
 */
public class A124836 extends Sequence0 {

  private final A124834 mTriangle = new A124834();
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(2 * ++mN, mN);
  }
}
