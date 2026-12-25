package irvine.oeis.a364;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.triangle.LabeledBlockCounts;
import java.util.ArrayList;
import java.util.List;

/**
 * A364450 Number of partitions of [n] without prime sized blocks.
 * @author Gregory Morse
 */
public class A364450 extends Sequence0 {

  private final List<Z> mValues = new ArrayList<>();
  private final LabeledBlockCounts mCounts = new LabeledBlockCounts();
  private final Fast mPrime = new Fast();

  @Override
  public Z next() {
    final int n = mValues.size();
    Z total = n == 0 ? Z.ONE : Z.ZERO;
    if (n > 0) {
      final Z[] choose = mCounts.binomial(n - 1);
      for (int k = 1; k <= n; ++k) {
        if (!mPrime.isPrime(k)) {
          total = total.add(choose[k - 1].multiply(mValues.get(n - k)));
        }
      }
    }
    mValues.add(total);
    return total;
  }
}
