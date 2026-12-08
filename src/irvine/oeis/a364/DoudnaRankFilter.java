package irvine.oeis.a364;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.DoudnaTree;

/**
 * Filters of a Doudna enumeration using blocks of binary ranks.
 * @author Gregory Morse
 */
abstract class DoudnaRankFilter extends Sequence1 {

  enum Rule {
    ODD_DIFFERENCE(false, true, true),
    ODD_MIRROR_DIFFERENCE(true, true, true),
    ODD_DESCENDANT(false, true, false),
    MIRROR_DESCENDANT(true, false, false);

    private final boolean mMirror;
    private final boolean mOdd;
    private final boolean mDifference;

    Rule(final boolean mirror, final boolean odd, final boolean difference) {
      mMirror = mirror;
      mOdd = odd;
      mDifference = difference;
    }
  }

  private final Rule mRule;
  private int mWidth = -1;
  private Iterator<Z> mTerms = Collections.emptyIterator();

  protected DoudnaRankFilter(final Rule rule) {
    mRule = rule;
  }

  private void select(final TreeMap<Z, Z> out, final Z label, final Z rank) {
    final int offset = mRule.mMirror ? 0 : 1;
    if (mRule.mDifference) {
      final Z index = (mRule.mMirror ? DoudnaTree.mirror(rank) : rank).add(offset);
      if (rank.bitLength() == mWidth && (!mRule.mOdd || index.isOdd()) && label.compareTo(index) <= 0) {
        out.put(index, index.subtract(label));
      }
    } else {
      final Z index = label.subtract(offset);
      if (index.bitLength() == mWidth && (!mRule.mOdd || label.isOdd())) {
        final Z word = mRule.mMirror ? DoudnaTree.mirror(index) : index;
        if (rank.equals(word.shiftRight(mWidth - rank.bitLength()))) {
          out.put(label, label);
        }
      }
    }
  }

  private void visit(final TreeMap<Z, Z> out, final Z top, final Z label, final Z rank, final int ones, final int first) {
    select(out, label, rank);
    // Prime j with exponent e contributes e consecutive ones after
    // j-1 zeros and the ones for previously selected smaller primes.
    for (int j = first; j + ones <= mWidth; ++j) {
      final Z p = Functions.PRIME.z(j);
      Z n = label;
      Z r = rank;
      for (int e = 1; j + ones + e - 1 <= mWidth; ++e) {
        n = n.multiply(p);
        if (n.compareTo(top) > 0) {
          break;
        }
        r = r.setBit(j + ones + e - 2);
        visit(out, top, n, r, ones + e, j + 1);
      }
    }
  }

  @Override
  public Z next() {
    while (!mTerms.hasNext()) {
      ++mWidth;
      final TreeMap<Z, Z> row = new TreeMap<>();
      final Z top = Z.ONE.shiftLeft(mWidth).subtract(mRule.mMirror ? 1 : 0);
      final int first = mRule.mOdd && !mRule.mDifference ? 2 : 1;
      visit(row, top, Z.ONE, Z.ZERO, 0, first);
      mTerms = row.values().iterator();
    }
    return mTerms.next();
  }
}
