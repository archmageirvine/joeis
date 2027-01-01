package irvine.oeis.a317;

import java.util.BitSet;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A317443 a(n) = number of k with 1 &lt;= k &lt;= n-1 such that a(k) + a(n-k) is not squarefree.
 * @author Gregory Morse
 */
public class A317443 extends Sequence1 {

  private final DynamicLongArray mTerms = new DynamicLongArray();
  private final BitSet mSquareFree = new BitSet();
  private int mN = 0;

  @Override
  public Z next() {
    // Each earlier term a(k) is at most k-1, so only sums below n occur.
    if (++mN > 1 && Predicates.SQUARE_FREE.is(mN - 1)) {
      mSquareFree.set(mN - 1);
    }
    int count = 0;
    for (int k = 1; k <= mN / 2; ++k) {
      if (!mSquareFree.get((int) (mTerms.get(k) + mTerms.get(mN - k)))) {
        count += 2 * k == mN ? 1 : 2;
      }
    }
    mTerms.set(mN, count);
    return Z.valueOf(count);
  }
}
