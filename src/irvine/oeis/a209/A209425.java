package irvine.oeis.a209;

import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A209425 Column 2 of triangle A209424.
 * @author Gregory Morse
 */
public class A209425 extends Sequence2 {

  private final A209424 mTriangle = new A209424();
  private int mN = 1;

  @Override
  public Z next() {
    mTriangle.skip(mN == 1 ? 5 : mN);
    ++mN;
    return mTriangle.next();
  }
}
