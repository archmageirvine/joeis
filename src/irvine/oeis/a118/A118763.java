package irvine.oeis.a118;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A118763 a(n) = smallest number not occurring earlier having in decimal representation to its predecessor Levenshtein distance = 1; a(0)=0.
 * @author Gregory Morse
 */
public class A118763 extends AbstractSequence {

  private final Set<Z> mUsed = new HashSet<>();
  private final Predicate<Z> mAccept;
  private Z mTerm;
  private Z mBest;

  /**
   * Construct a greedy walk by single decimal edits.
   * @param offset first index
   * @param start initial term
   * @param accept admissible successors
   */
  protected A118763(final int offset, final Z start, final Predicate<Z> accept) {
    super(offset);
    mTerm = start;
    mAccept = accept;
  }

  /** Construct the sequence. */
  public A118763() {
    this(0, Z.ZERO, k -> true);
  }

  private void consider(final String s) {
    if (!s.isEmpty() && (s.length() == 1 || s.charAt(0) != '0')) {
      final Z k = new Z(s);
      if ((mBest == null || k.compareTo(mBest) < 0) && !mUsed.contains(k) && mAccept.test(k)) {
        mBest = k;
      }
    }
  }

  @Override
  public Z next() {
    if (!mUsed.isEmpty() && mTerm != null) {
      final String s = mTerm.toString();
      mBest = null;
      for (int i = 0; i <= s.length(); ++i) {
        final String left = s.substring(0, i);
        final String right = s.substring(i);
        if (i < s.length()) {
          consider(left + right.substring(1));
        }
        for (char c = '0'; c <= '9'; ++c) {
          consider(left + c + right);
          if (i < s.length()) {
            consider(left + c + right.substring(1));
          }
        }
      }
      mTerm = mBest;
    }
    if (mTerm != null) {
      mUsed.add(mTerm);
    }
    return mTerm;
  }
}
