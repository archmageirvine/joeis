package irvine.oeis.a327;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A327453 Lexicographically earliest sequence of distinct positive numbers such that if we add three successive digits the result is divisible by 3.
 * @author Gregory Morse
 */
public class A327453 extends Sequence1 {

  private final int mWidth;
  private final String[] mPrevious;
  private final Set<Z> mUsed = new HashSet<>();
  private int mPhase = 0;

  /**
   * Construct the sequence.
   * @param width number of successive digits in each sum (2 to 10)
   */
  protected A327453(final int width) {
    mWidth = width;
    mPrevious = new String[width];
  }

  /** Construct the sequence. */
  public A327453() {
    this(3);
  }

  // Subtract adjacent window sums: residues repeat with period mWidth.
  // Greed fixes the first mWidth-1 digits to 1, 2, ..., mWidth-1.
  private char first(final int i) {
    final int r = (mPhase + i + 1) % mWidth;
    final int d = r == 0 && (mWidth & 1) == 0 ? mWidth / 2 : r;
    return (char) ('0' + (i == 0 && d == 0 ? mWidth : d));
  }

  private String advance(final String previous) {
    if (previous != null) {
      final char[] digits = previous.toCharArray();
      for (int i = digits.length - 1; i >= 0; --i) {
        if (digits[i] + mWidth <= '9') {
          digits[i] += mWidth;
          return new String(digits);
        }
        digits[i] = first(i);
      }
    }
    final char[] digits = new char[previous == null ? 1 : previous.length() + 1];
    for (int i = 0; i < digits.length; ++i) {
      digits[i] = first(i);
    }
    return new String(digits);
  }

  @Override
  public Z next() {
    Z t;
    do {
      mPrevious[mPhase] = advance(mPrevious[mPhase]);
      t = new Z(mPrevious[mPhase]);
    } while (!mUsed.add(t));
    mPhase = (mPhase + mPrevious[mPhase].length()) % mWidth;
    return t;
  }
}
