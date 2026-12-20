package irvine.oeis.a005;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A005282 Mian-Chowla sequence (a B_2 sequence): a(1) = 1; for n&gt;1, a(n) = smallest number &gt; a(n-1) such that the pairwise sums of elements are all distinct.
 * @author Sean A. Irvine
 */
public class A005282 extends AbstractSequence implements Iterable<Z> {

  private final List<Z> mTerms = new ArrayList<>();
  private final Set<Z> mDifferences = new HashSet<>();
  private final Z[] mSeed;

  /**
   * Greedy extension of a given B2 sequence.
   * @param offset first index
   * @param seed initial terms
   */
  protected A005282(final int offset, final Z... seed) {
    super(offset);
    mSeed = seed.clone();
  }

  /**
   * Construct a Mian-Chowla sequence
   * @param first first term
   * @param second second term
   */
  public A005282(final Z first, final Z second) {
    this(1, first, second);
  }

  /** Construct the sequence. */
  public A005282() {
    this(Z.ONE, Z.TWO);
  }

  @Override
  public Iterator<Z> iterator() {
    return mTerms.iterator();
  }

  private boolean isOk(final Z n) {
    for (int k = mTerms.size() - 1; k >= 0; --k) {
      if (mDifferences.contains(n.subtract(mTerms.get(k)))) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    // Distinct pair sums (including doubles) are equivalent to distinct positive differences.
    Z n;
    if (mTerms.size() < mSeed.length) {
      n = mSeed[mTerms.size()];
    } else {
      n = mTerms.get(mTerms.size() - 1);
      do {
        n = n.add(1);
      } while (!isOk(n));
    }
    for (final Z t : mTerms) {
      mDifferences.add(n.subtract(t));
    }
    mTerms.add(n);
    return n;
  }
}
