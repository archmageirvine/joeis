package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a214.A214152;

/**
 * A269021 Number of permutations of [2n] containing an increasing subsequence of length n.
 * @author Gregory Morse
 */
public class A269021 extends Sequence0 {

  private final A214152 mCounts = new A214152();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.triangleElement(2 * mN, mN);
  }
}
