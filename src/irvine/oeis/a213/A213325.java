package irvine.oeis.a213;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A213325 Number of ways to write n = q + sum_{k=1}^m(-1)^{m-k}p_k, where p_k is the k-th prime, and q is a practical number with q-4 and q+4 also practical.
 * @author Gregory Morse
 */
public class A213325 extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private final List<Z> mSums = new ArrayList<>();
  private final BitSet mTriples = new BitSet();
  private Z mSum = Z.ZERO;
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN > 4 && Predicates.PRACTICAL.is(mN - 4)
      && Predicates.PRACTICAL.is(mN) && Predicates.PRACTICAL.is(mN + 4)) {
      mTriples.set(mN);
    }
    // Both the odd and the even subsequences of alternating sums increase.
    while (mSums.size() < 2 || mSums.get(mSums.size() - 1).compareTo(mN) < 0
      || mSums.get(mSums.size() - 2).compareTo(mN) < 0) {
      mSum = mPrimes.next().subtract(mSum);
      mSums.add(mSum);
    }
    long count = 0;
    for (final Z s : mSums) {
      if (s.compareTo(mN) < 0 && mTriples.get(mN - s.intValueExact())) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
