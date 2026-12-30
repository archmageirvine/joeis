package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Greedily concatenate distinct integers subject to a sliding decimal window.
 * @author Gregory Morse
 */
public abstract class GreedyDigitWindow extends Sequence1 {

  private final int mWidth;
  private final boolean mIncreasing;
  private final Set<String> mUsed = new HashSet<>();
  private final Map<String, String> mLast = new HashMap<>();
  private String mSuffix = "";
  private boolean mZero;

  /**
   * Construct the sequence.
   * @param width number of consecutive digits to test
   * @param zero start with zero
   * @param increasing require increasing terms
   */
  protected GreedyDigitWindow(final int width, final boolean zero, final boolean increasing) {
    mWidth = width;
    mZero = zero;
    mIncreasing = increasing;
  }

  /**
   * Test the next window, including shorter initial prefixes.
   * @param window decimal digits
   * @return whether the digits are allowed
   */
  protected abstract boolean accept(String window);

  private String search(final String suffix, final char[] digits, final int pos, final String lower) {
    if (pos == digits.length) {
      final String t = new String(digits);
      if (!mUsed.contains(t)) {
        // Leave at least one possible nonzero leading digit for the next term.
        for (char d = '1'; d <= '9'; ++d) {
          if (accept(suffix + d)) {
            return t;
          }
        }
      }
      return null;
    }
    final char start = lower == null ? (pos == 0 ? '1' : '0') : lower.charAt(pos);
    for (char d = start; d <= '9'; ++d) {
      final String window = suffix + d;
      if (accept(window)) {
        digits[pos] = d;
        final String t = search(window.length() == mWidth ? window.substring(1) : window, digits, pos + 1, d == start ? lower : null);
        if (t != null) {
          return t;
        }
      }
    }
    return null;
  }

  @Override
  public Z next() {
    if (mZero) {
      mZero = false;
      mSuffix = "0";
      return Z.ZERO;
    }
    // With a repeated suffix, every smaller choice remains unavailable.
    final String key = mIncreasing ? "" : mSuffix;
    final String lower = mLast.get(key);
    int length = lower == null ? 1 : lower.length();
    String t = search(mSuffix, new char[length], 0, lower);
    while (t == null) {
      t = search(mSuffix, new char[++length], 0, null);
    }
    mLast.put(key, t);
    mUsed.add(t);
    mSuffix += t;
    mSuffix = mSuffix.substring(Math.max(0, mSuffix.length() - mWidth + 1));
    return new Z(t);
  }
}
