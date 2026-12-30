package irvine.oeis.a377;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A377961 Lexicographically earliest sequence of distinct positive integers such that the successive digits of the odd and even bisections are pairwise distinct.
 * @author Gregory Morse
 */
public class A377961 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final StringBuilder[] mDigits = {new StringBuilder(), new StringBuilder()};
  private int mSide = 0;

  private boolean matches(final String s, final StringBuilder other) {
    for (int i = 0; i < s.length() && i < other.length(); ++i) {
      if (s.charAt(i) == other.charAt(i)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    final StringBuilder current = mDigits[mSide];
    mSide ^= 1;
    final StringBuilder other = mDigits[mSide];
    int t = mUsed.nextClearBit(1);
    while (matches(String.valueOf(t), other)) {
      t = mUsed.nextClearBit(t + 1);
    }
    mUsed.set(t);
    current.append(t);
    final int paired = Math.min(current.length(), other.length());
    current.delete(0, paired);
    other.delete(0, paired);
    return Z.valueOf(t);
  }
}
