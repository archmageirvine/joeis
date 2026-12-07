package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A334596 Number of values in A334556 with binary length n.
 * @author Gregory Morse
 */
public class A334596 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return ++mN == 1 ? Z.TWO : XorTriangle.count(mN);
  }
}
