package irvine.oeis.a291;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A291885 Number of symmetrically unique Dyck paths of semilength 2n and height n.
 * @author Gregory Morse
 */
public class A291885 extends Sequence0 {

  private final A291883 mPaths = new A291883();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mPaths.a(2L * mN, mN);
  }
}
