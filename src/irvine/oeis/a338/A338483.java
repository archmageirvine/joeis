package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000005;
import java.util.HashMap;
import java.util.Map;

/**
 * A338483 a(n) is the smallest number having n smaller numbers with the same number of divisors.
 * @author Gregory Morse
 */
public class A338483 extends Sequence1 {

  private final A000005 mTau = new A000005();
  private final Map<Z, Integer> mCounts = new HashMap<>();
  private long mN = 0;
  private int mRecord = 1;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final int count = mCounts.merge(mTau.next(), 1, Integer::sum);
      if (count > mRecord) {
        mRecord = count;
        return Z.valueOf(mN);
      }
    }
  }
}
