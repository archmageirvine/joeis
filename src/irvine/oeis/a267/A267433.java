package irvine.oeis.a267;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a214.A214015;

/**
 * A267433 Number of permutations of [2n] with longest increasing subsequence of length n.
 * @author Gregory Morse
 */
public class A267433 extends Sequence0 {

  private final A214015 mCounts = new A214015();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.bounded(2 * mN, mN).subtract(mCounts.bounded(2 * mN, mN - 1));
  }
}
