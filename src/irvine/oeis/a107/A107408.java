package irvine.oeis.a107;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A107408 Form the sum of the digits of a(n); a(n+1) is the smallest unused integer having a copy of every digit of this sum.
 * @author Gregory Morse
 */
public class A107408 extends Sequence0 {

  private final BitSet mUsed = new BitSet();
  private int mLast = -1;
  private int mLeast = 1;

  private boolean accept(final int k) {
    final StringBuilder digits = new StringBuilder(Integer.toString(k));
    for (final char c : Integer.toString(Functions.DIGIT_SUM.i(mLast)).toCharArray()) {
      final int pos = digits.indexOf(String.valueOf(c));
      if (pos < 0) {
        return false;
      }
      digits.deleteCharAt(pos);
    }
    return true;
  }

  @Override
  public Z next() {
    if (mLast == -1) {
      mLast = 0;
      return Z.ZERO;
    }
    int k = mLeast;
    while (!accept(k)) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mLast = k;
    return Z.valueOf(k);
  }
}
