package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a214.A214015;

/**
 * A269042 Number of permutations of [2n] avoiding the pattern 12...n.
 * @author Gregory Morse
 */
public class A269042 extends Sequence0 {

  private final A214015 mCounts = new A214015();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    return mCounts.bounded(2 * mN, mN - 1);
  }
}
