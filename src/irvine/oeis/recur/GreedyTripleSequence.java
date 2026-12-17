package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * Increasing greedy sequences avoiding a function of three earlier terms.
 * @author Gregory Morse
 */
public class GreedyTripleSequence extends Sequence1 implements DirectSequence {

  /** A function increasing in each of its first two arguments. */
  @FunctionalInterface
  protected interface Triple {
    /**
     * Compute a forbidden value.
     * @param x least term
     * @param y middle term
     * @param z greatest term
     * @return value to exclude
     */
    Z apply(Z x, Z y, Z z);
  }

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final HashSet<Z> mForbidden = new HashSet<>();
  private final Triple mTriple;
  private final int mGap;
  private Z mLimit = Z.ZERO;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param triple function of three earlier terms
   * @param distinct whether the three terms must be distinct
   * @param initial initial terms
   */
  protected GreedyTripleSequence(final Triple triple, final boolean distinct, final long... initial) {
    mTriple = triple;
    mGap = distinct ? 1 : 0;
    for (final long t : initial) {
      mTerms.add(Z.valueOf(t));
    }
  }

  private void exclude(final int k, final Z lower) {
    final Z z = mTerms.get(k);
    for (int j = mGap; j <= k - mGap; ++j) {
      final Z y = mTerms.get(j);
      for (int i = 0; i <= j - mGap; ++i) {
        final Z value = mTriple.apply(mTerms.get(i), y, z);
        if (value.compareTo(mLimit) > 0) {
          if (i == 0) {
            return;
          }
          break;
        }
        if (value.compareTo(lower) >= 0) {
          mForbidden.add(value);
        }
      }
    }
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n) - 1;
    while (mTerms.size() <= index) {
      Z t = mTerms.get(mTerms.size() - 1);
      do {
        t = t.add(1);
        if (t.compareTo(mLimit) > 0) {
          // Revisit old triples only when the previous window is exhausted.
          mLimit = t.multiply2();
          for (int k = 0; k < mTerms.size(); ++k) {
            exclude(k, t);
          }
        }
      } while (mForbidden.remove(t));
      mTerms.add(t);
      exclude(mTerms.size() - 1, t.add(1));
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
