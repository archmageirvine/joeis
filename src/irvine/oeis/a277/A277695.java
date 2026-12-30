package irvine.oeis.a277;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277695 Permutation of natural numbers: a(1) = 1; for n &gt; 1, if A277815(n) = 0, a(n) = 2*a(A277814(n)-1), otherwise a(n) = 1 + 2*a(A277815(n)).
 * @author Gregory Morse
 */
public class A277695 extends Sequence1 {

  private final A277815 mPrevious = new A277815();
  private final List<Z> mTerms = new ArrayList<>();
  private int mDistinct = 0;

  @Override
  public Z next() {
    if (mTerms.isEmpty()) {
      mPrevious.skip(2);
      mTerms.add(Z.ONE);
      return Z.ONE;
    }
    final int prev = mPrevious.next().intValueExact();
    final Z term = prev == 0 ? mTerms.get(mDistinct++).multiply2() : mTerms.get(prev - 1).multiply2().add(1);
    mTerms.add(term);
    return term;
  }
}
