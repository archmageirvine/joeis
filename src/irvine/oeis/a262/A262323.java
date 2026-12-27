package irvine.oeis.a262;

import java.util.ArrayList;
import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A262323 Lexicographically earliest sequence of distinct terms such that the decimal representations of two consecutive terms overlap.
 * @author Gregory Morse
 */
public class A262323 extends Sequence1 {

  private final int mBase;
  private final BitSet mUsed = new BitSet();
  private final ArrayList<String> mDigits = new ArrayList<>();
  private int mLeast = 1;
  private String mPrev;

  protected A262323(final int base) {
    mBase = base;
  }

  private boolean overlaps(final String s) {
    if (mPrev == null || mPrev.contains(s) || s.contains(mPrev)) {
      return true;
    }
    for (int k = 1; k < Math.min(s.length(), mPrev.length()); ++k) {
      if (s.regionMatches(0, mPrev, mPrev.length() - k, k) || mPrev.regionMatches(0, s, s.length() - k, k)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    for (int k = mLeast; ; k = mUsed.nextClearBit(k + 1)) {
      while (mDigits.size() <= k) {
        mDigits.add(Integer.toString(mDigits.size(), mBase));
      }
      if (overlaps(mDigits.get(k))) {
        mUsed.set(k);
        mPrev = mDigits.get(k);
        mLeast = mUsed.nextClearBit(mLeast);
        return Z.valueOf(k);
      }
    }
  }

  /** Construct the sequence. */
  public A262323() {
    this(10);
  }
}
