package irvine.oeis.a103;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A103419 Number of compositions of n in which the least part is odd.
 * @author Gregory Morse
 */
public class A103419 extends Sequence1 {

  private int mN;
  private Z[] mTerms = new Z[1];

  @Override
  public Z next() {
    if (++mN == mTerms.length) {
      mTerms = new Z[2 * mN];
      Arrays.fill(mTerms, Z.ZERO);
      for (int k = 1; k < mTerms.length; ++k) {
        // Compositions with minimum at least k, included with alternating signs.
        final Z[] counts = new Z[mTerms.length];
        Arrays.fill(counts, Z.ZERO);
        counts[0] = Z.ONE;
        Z sum = Z.ZERO;
        for (int i = k; i < counts.length; ++i) {
          sum = sum.add(counts[i - k]);
          counts[i] = sum;
          mTerms[i] = (k & 1) == 1 ? mTerms[i].add(sum) : mTerms[i].subtract(sum);
        }
      }
    }
    return mTerms[mN];
  }
}
