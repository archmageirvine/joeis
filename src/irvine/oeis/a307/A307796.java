package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BinaryTripleCounts;

/**
 * A307796 Number T(n,k) of binary words of length n such that k is the difference of numbers of occurrences of subword 101 and subword 010; triangle T(n,k), n&gt;=0, -floor(n/3)&lt;=k&lt;=floor(n/3), read by rows.
 * @author Gregory Morse
 */
public class A307796 extends Sequence0 {

  private final BinaryTripleCounts mCounts = new BinaryTripleCounts(1);
  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN / 3) {
      mK = -(++mN / 3);
    }
    return mCounts.count(mN, mK);
  }
}
